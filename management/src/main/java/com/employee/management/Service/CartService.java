package com.employee.management.Service;

import com.employee.management.Models.CartItem;
import com.employee.management.Models.Product;
import com.employee.management.Models.Student;
import com.employee.management.Repository.CartRepository;
import com.employee.management.Repository.ProductRepository;
import com.employee.management.Repository.StudentRepository;
import com.employee.management.Request.CartItemRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.concurrent.atomic.LongAccumulator;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final StudentRepository studentRepository;
    public Boolean addToCart(String student_id,CartItemRequest request) {
        Optional<Product>  productOpt = productRepository.findById(request.getProduct().getId());
        if(productOpt.isPresent()){
            return false;
        }
        Product product=productOpt.get();
        if(product.getStockQuantity()< request.getQuantity()){
            return false;
        }
        Optional<Student> studentOpt=studentRepository.findById(Long.valueOf(student_id));
        if(studentOpt.isEmpty()){
            return false;
        }
        Student student1=studentOpt.get();
        CartItem existingCartItem=cartRepository.findByStudentAndProduct(student1,product);
        if(existingCartItem!=null){
            existingCartItem.setQuantity(existingCartItem.getQuantity()+request.getQuantity());
            existingCartItem.setPrice(existingCartItem.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartRepository.save(existingCartItem);
        }else{
            CartItem cartItem=new CartItem();
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(request.getPrice());
            cartItem.setStudent(student1);
            cartRepository.save(cartItem);
        }
        return true;
    }
}
