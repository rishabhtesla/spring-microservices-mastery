package com.rishabh.microservices.saga;

import java.math.BigDecimal;

/** Remote payment capability; false means a known business rejection. */
public interface PaymentPort {
    boolean charge(long orderId, BigDecimal total);
}
