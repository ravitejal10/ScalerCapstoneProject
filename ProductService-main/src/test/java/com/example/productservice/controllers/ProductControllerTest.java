package com.example.productservice.controllers;

import com.example.productservice.exceptions.ProductLimitReachedException;
import com.example.productservice.models.Product;
import com.example.productservice.services.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
class ProductControllerTest {

    @MockBean
    ProductService productService;

    @Autowired
    ProductController productController;

    @BeforeEach
    void setup() {
        //Arrange
        Product product = new Product();
        product.setTitle("Galaxy book");
        product.setId(1L);
        //Rule
        when(productService.getProductById(any(Long.class))).thenReturn(product);
    }

    @Test
    void Test_WhenGetProductByIdIsCalled_ThenReturnProduct() throws ProductLimitReachedException {

        //Act
        ResponseEntity<Product> responseEntity = productController.getProductById(1L);

        //Assert
        assertNotNull(responseEntity);
        assertNotNull(responseEntity.getBody());
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(1L, responseEntity.getBody().getId());
        assertEquals("Galaxy book", responseEntity.getBody().getTitle());
    }

    @Test
    void Test_WhenGetProductByIdIsCalled_ReturnException() {
        //Rule
        when(productService.getProductById(any(Long.class)))
                .thenThrow(new RuntimeException("Something went wrong"));

        assertThrows(RuntimeException.class, () -> productController.getProductById(1L));
    }

//    @Test
//    void Test_WhenGetProductByIdIsCalled_ThenReturnRealProductService() throws ProductLimitReachedException {
//        when(productService.getProductById(any(Long.class))).thenCallRealMethod();
//
//        //Act
//        ResponseEntity<Product> responseEntity = productController.getProductById(1L);
//
//        //Assert
//        assertNotNull(responseEntity);
//        assertNotNull(responseEntity.getBody());
//        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
//        assertEquals(1L, responseEntity.getBody().getId());
//        assertEquals("Galaxy book", responseEntity.getBody().getTitle());
//    }
}