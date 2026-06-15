package com.employee.management.Service;

import com.employee.management.Models.CartItem;
import com.employee.management.Models.Product;
import com.employee.management.Models.Student;
import com.employee.management.Repository.CartRepository;
import com.employee.management.Repository.ProductRepository;
import com.employee.management.Repository.StudentRepository;
import com.employee.management.Request.CartItemRequest;
import lombok.RequiredArgsConstructor;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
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
    public boolean deleteItemFromCart(String studentId,Long productId){
        Optional<Product> productopt=productRepository.findById(productId);
        Optional<Student> studentopt=studentRepository.findById(Long.valueOf(studentId));
        if(productopt.isPresent() && studentopt.isPresent()){
            cartRepository.deleteByStudentIdAndProductId(studentopt.get(),productopt.get());
            return true;
        }
        
        return false;
        
    }
    public List<CartItem> getCart(String studentId){
        Optional<Student> studentOpt = studentRepository.findById(Long.valueOf(studentId));
        if (studentOpt.isEmpty()) {
            return List.of();
        }
        Student student = studentOpt.get();
        return cartRepository.findAll().stream()
                .filter(cartItem -> cartItem.getStudent().equals(student))
                .toList();
    }
}
