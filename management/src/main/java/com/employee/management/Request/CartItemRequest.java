package com.employee.management.Request;

import com.employee.management.Models.Product;
import com.employee.management.Models.Student;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemRequest {
    private Long id;
    private Student student;
    private Product product;
    private int quantity;
    private BigDecimal price;
}
