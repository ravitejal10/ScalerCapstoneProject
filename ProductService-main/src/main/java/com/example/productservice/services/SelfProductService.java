package com.example.productservice.services;

import com.example.productservice.models.Category;
import com.example.productservice.models.Product;
import com.example.productservice.repos.CategoryRepo;
import com.example.productservice.repos.ProductRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
@Primary
public class SelfProductService implements ProductService {

    private ProductRepo productRepo;
    private CategoryRepo categoryRepo;
    private RedisTemplate<String, Object> redisTemplate;

    @Value("${redis-cache-ttl}")
    private long redisCacheTtl;

    public SelfProductService(ProductRepo productRepo, CategoryRepo categoryRepo, RedisTemplate<String, Object> redisTemplate) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
        this.redisTemplate = redisTemplate;
    }

    @Override
//    @Cacheable(value = "PRODUCTS", key = "'PRODUCTS ' + #id")
    public Product getProductById(Long id) {
//        Product productFromCache = (Product) redisTemplate.opsForHash().get("PRODUCTS", "PRODUCTS " + id);
        Product productFromCache = (Product) redisTemplate.opsForValue().get("PRODUCTS " + id);

        if (productFromCache != null) {
            // Cache hit
            return productFromCache;
        }

        Optional<Product> productFromDB = productRepo.findById(id);
        if(productFromDB.isEmpty()) {
            throw new EntityNotFoundException("Product not found");
        }

//        redisTemplate.opsForHash().put("PRODUCTS", "PRODUCTS " + productFromDB.get().getId(), productFromDB.get());
        redisTemplate.opsForValue().set("PRODUCTS " + id, productFromDB.get(), redisCacheTtl, TimeUnit.SECONDS);

        return productFromDB.get();
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product createProduct(Product product) {
        Category category = product.getCategory();
        if (category.getId() == null) {
            Category savedCategory = categoryRepo.save(category);
            product.setCategory(savedCategory);
        }
        return productRepo.save(product);
    }

    @Override
    public Product replaceProduct(Long id, Product product) {
        return null;
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        return null;
    }

    @Override
    public Product deleteProduct() {
        return null;
    }
}
