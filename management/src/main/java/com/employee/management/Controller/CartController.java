package com.employee.management.Controller;

import com.employee.management.Request.CartItemRequest;
import com.employee.management.Service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-Student-Id") String student_id, @RequestBody CartItemRequest request) {
        if(cartService.addToCart(student_id,request)){
            return ResponseEntity.badRequest().body("Product is not added...");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
