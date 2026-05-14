package org.example.practicaparcial.repository;

import org.example.practicaparcial.domain.entity.Product;
import org.example.practicaparcial.domain.enums.Category;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByName(String name);
    boolean existsById(@NonNull Long id);
    List<Product> findByCategoryAndAvailable(Category category, Boolean available);
    Product getProductById(Long id);
}
