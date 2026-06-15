package com.employee.management.Response;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class ProductResponse {
        private long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private String imageUrl;
    private Boolean active=true;
}