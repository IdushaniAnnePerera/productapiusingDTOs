package com.example.productapi.service;

import com.example.productapi.dto.ProductDTO;
import com.example.productapi.entity.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(ProductDTO productDTO);
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    void deleteProductByName(String name);
}

