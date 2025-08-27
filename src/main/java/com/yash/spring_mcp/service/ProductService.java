package com.yash.spring_mcp.service;


import com.yash.spring_mcp.document.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    List<Product> getAllProducts();

    Optional<Product> getProductById(String id);

    Optional<Product> getProductByName(String name);

    Product createProduct(Product product);

    Product updateProduct(String id, Product product);

    void deleteProduct(String id);

    boolean productExistsByName(String name);
}

