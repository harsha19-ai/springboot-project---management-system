package com.employee.management.Response;

import java.math.BigDecimal;

import lombok.Data;
@Data
public class OrderResponse {
    private Long id;
    private BigDecimal totalAmount;
    
}
