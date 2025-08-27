package com.yash.spring_mcp.repository;

import com.yash.spring_mcp.document.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends MongoRepository<CartItem, String> {
    CartItem findByProductId(String productId);
    void deleteByProductId(String productId);
    CartItem findByProductName(String productName);
}
