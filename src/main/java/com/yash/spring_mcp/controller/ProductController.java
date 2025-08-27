package com.yash.spring_mcp.controller;


import com.yash.spring_mcp.document.Product;
import com.yash.spring_mcp.dto.ProductDTO;
import com.yash.spring_mcp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static com.yash.spring_mcp.converter.ProductEntityToDTOConverter.convert;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductDTO> getAllProducts() {
        return productService.getAllProducts().stream()
                .map(product -> convert(product))
                .collect(Collectors.toUnmodifiableList());
    }

    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable String id) {
        return convert(productService.getProductById(id).orElseThrow(() -> new RuntimeException("Product not found")));
    }

    @PostMapping
    public ProductDTO createProduct(@RequestBody Product product) {
        return convert(productService.createProduct(product));
    }

    @PutMapping("/{id}")
    public ProductDTO updateProduct(@PathVariable String id, @RequestBody Product product) {
        return convert(productService.updateProduct(id, product));
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
    }
}
