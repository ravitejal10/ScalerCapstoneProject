package com.example.productservice.repos;

import com.example.productservice.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category, Long> {
    @Override
    Category save(Category category); // create and update


    Optional<Category> findById(Long id);
}
