package com.example.productservice.controllers;


import com.example.productservice.models.Product;
import com.example.productservice.services.ProductService;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.when;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.NoSuchElementException;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerMVCTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean(name = "selfProductService")
    private ProductService productService;

    @Test
    public void Test_WhenGetProductByIdIsCalled_ThenReturnProduct() throws Exception {
        // Arrange
        Long productId = 1L;
        Product mockProduct = new Product();
        mockProduct.setId(productId);
        mockProduct.setTitle("Sample Product");

        when(productService.getProductById(productId)).thenReturn(mockProduct);

        // Act & Assert
        mockMvc.perform(get("/products/{id}", productId)
                        .accept(MediaType.APPLICATION_JSON))
                        .andExpect(status().isOk())
                        .andExpect(jsonPath("$.id").value(productId))
                        .andExpect(jsonPath("$.title").value("Sample Product"));
    }

    @Test
    public void Test_WhenGetProductById_ThenReturnProductLimitReachedException() throws Exception {
        Long productId = 123L;

        when(productService.getProductById(productId)).thenThrow(new NoSuchElementException("Product not found"));

        mockMvc.perform(get("/products/{id}", productId)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError()); // Or the status your exception handler returns
    }
}
