package com.yash.spring_mcp.tools;


import com.yash.spring_mcp.converter.ProductEntityToDTOConverter;
import com.yash.spring_mcp.document.Product;
import com.yash.spring_mcp.dto.ProductDTO;
import com.yash.spring_mcp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class ProductMcpService {

    private final ProductService productService;

    @Tool(name = "createProduct", description = "Create a new product")
    public ProductDTO createProduct(Product product) {
        return Stream.of(productService.createProduct(product))
                .map(ProductEntityToDTOConverter::convert)
                .findFirst().get();
    }

    @Tool(name = "getAllProducts", description = "Get all products")
    public List<ProductDTO> getAllProducts() {
        return productService.getAllProducts()
                .stream().map(ProductEntityToDTOConverter::convert)
                .collect(Collectors.toUnmodifiableList());
    }

    @Tool(name = "getProductById", description = "Get product by ID")
    public ProductDTO getProductById(String id) {
        return productService.getProductById(id)
                .stream()
                .findFirst()
                .map(ProductEntityToDTOConverter::convert)
                .orElse(null);
    }

    @Tool(name = "getProductByName", description = "Get product by name")
    public ProductDTO getProductByName(String name) {
        return productService.getProductByName(name)
                .stream()
                .findFirst()
                .map(ProductEntityToDTOConverter::convert)
                .orElse(null);
    }

    @Tool(name = "updateProduct", description = "Update product by ID")
    public ProductDTO updateProduct(String id, Product product) {
        return Stream.of(productService.updateProduct(id, product))
                .map(ProductEntityToDTOConverter::convert)
                .findFirst().get();
    }

    @Tool(name = "deleteProduct", description = "Delete product by ID")
    public String deleteProduct(String id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
}
