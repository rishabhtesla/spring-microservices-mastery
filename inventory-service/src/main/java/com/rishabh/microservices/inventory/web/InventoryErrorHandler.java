package com.rishabh.microservices.inventory.web;

import com.rishabh.microservices.inventory.application.InventoryApplicationService.UnknownSkuException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class InventoryErrorHandler {
    /** Converts an inventory-owned domain error to the service's HTTP contract. */
    @ExceptionHandler(UnknownSkuException.class)
    ProblemDetail unknownSku(UnknownSkuException exception) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
        problem.setTitle("Inventory item not found");
        return problem;
    }
}
