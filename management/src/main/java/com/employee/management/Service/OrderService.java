package com.employee.management.Service;
import com.employee.management.Models.CartItem;
import com.employee.management.Models.Student;
import com.employee.management.Repository.StudentRepository;
import com.employee.management.Response.*;

import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.Optional;

import org.hibernate.mapping.List;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final StudentRepository studentRepository;
    private final CartService cartService;
    public Optional<OrderResponse> createOrder (String studentId){
        List<CartItem> cartItems=cartService.getCart(studentId);
        if (cartItems.isEmpty()){
            return Optional.empty();
        }
        Optional<Student>studentOptional=studentRepository.findById(Long.valueOf(studentId);
    if(studentOptional.isEmpty()){
        return Optional.empty();
    })
    BigDecimal totalPrice=cartItems.stream()
    .map(CartItem::getPrice) Stream<BigDecimal>
    .reduce(BigDecimal.ZERO,BigDecimal::add);
        

    }
}
