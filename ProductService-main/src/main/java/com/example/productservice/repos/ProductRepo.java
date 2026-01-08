package com.example.productservice.repos;

import com.example.productservice.models.Product;
import com.example.productservice.projections.ProductwithTitleandDesc;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    @Override
    Product save(Product product); // create and update

    void delete(Product product);

    Optional<Product> findById(Long id);

    // HQL
    @Query("select p.title as title, p.description as description from Product p where p.id =: id")
    ProductwithTitleandDesc someRandomQuery(@Param("id") Long id);

    // SQL
    @Query(value = "select title, description from product where id =: id", nativeQuery = true)
    ProductwithTitleandDesc someRandomQuery1(@Param("id") Long id);

    List<Product> findByTitleContains(String title, Pageable pageable);
}
