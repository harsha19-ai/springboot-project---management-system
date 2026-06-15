package com.employee.management.Repository;

import com.employee.management.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("""
            Select p
            From Product p
            Where p.active=true
            AND (
                LOWER(p.name)LIKE LOWER(CONCAT('%',:keyword,'%'))
                OR LOWER(p.category)LIKE LOWER(CONCAT('%',:keyword,'%'))
            )
            """)
    List<Product>SearchProduct(@Param("keyword") String keyword);
}
