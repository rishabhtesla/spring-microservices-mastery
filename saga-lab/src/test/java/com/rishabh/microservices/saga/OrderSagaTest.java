package com.rishabh.microservices.saga;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderSagaTest {
    @Mock InventoryPort inventory;
    @Mock PaymentPort payment;
    @Mock OrderStatusPort orders;

    @Test
    void confirmsAfterInventoryAndPaymentSucceed() {
        when(inventory.reserve(1L, "BOOK-1", 2)).thenReturn(true);
        when(payment.charge(1L, new BigDecimal("20.00"))).thenReturn(true);
        OrderSaga saga = new OrderSaga(inventory, payment, orders);

        assertEquals(OrderSaga.Outcome.CONFIRMED,
                saga.execute(1L, "BOOK-1", 2, new BigDecimal("20.00")));

        InOrder sequence = inOrder(inventory, payment, orders);
        sequence.verify(inventory).reserve(1L, "BOOK-1", 2);
        sequence.verify(payment).charge(1L, new BigDecimal("20.00"));
        sequence.verify(orders).confirm(1L);
    }

    @Test
    void paymentRejectionCompensatesCommittedReservation() {
        when(inventory.reserve(1L, "BOOK-1", 2)).thenReturn(true);
        when(payment.charge(1L, new BigDecimal("20.00"))).thenReturn(false);
        OrderSaga saga = new OrderSaga(inventory, payment, orders);

        assertEquals(OrderSaga.Outcome.REJECTED_PAYMENT,
                saga.execute(1L, "BOOK-1", 2, new BigDecimal("20.00")));

        verify(inventory).release(1L, "BOOK-1", 2);
        verify(orders).reject(1L, "payment declined");
    }

    @Test
    void ambiguousPaymentFailureRequiresReconciliationInsteadOfBlindRelease() {
        when(inventory.reserve(1L, "BOOK-1", 2)).thenReturn(true);
        when(payment.charge(1L, new BigDecimal("20.00")))
                .thenThrow(new RuntimeException("timeout after send"));
        OrderSaga saga = new OrderSaga(inventory, payment, orders);

        assertEquals(OrderSaga.Outcome.REQUIRES_RECONCILIATION,
                saga.execute(1L, "BOOK-1", 2, new BigDecimal("20.00")));

        verify(inventory, never()).release(1L, "BOOK-1", 2);
        verify(orders, never()).confirm(1L);
        verify(orders, never()).reject(1L, "payment declined");
    }
}
