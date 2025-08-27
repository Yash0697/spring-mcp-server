package com.yash.spring_mcp.tools;

import com.yash.spring_mcp.converter.CartItemEntityToDTOConverter;
import com.yash.spring_mcp.document.CartItem;
import com.yash.spring_mcp.document.Product;
import com.yash.spring_mcp.dto.CartItemDTO;
import com.yash.spring_mcp.repository.CartItemRepository;
import com.yash.spring_mcp.service.ProductService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShoppingCartMCPService {

    private final CartItemRepository cartItemRepository;
    private final ProductService productService;

    public ShoppingCartMCPService(CartItemRepository cartItemRepository, ProductService productService) {
        this.cartItemRepository = cartItemRepository;
        this.productService = productService;
    }

    @Tool(name = "addToCart", description = "Add the given product to cart. If the product doesn't exist or is out of stock, throw suitable error msg, if product is already in cart, update the quantity")
    public String addToCart(@ToolParam String productName, @ToolParam int productQuantity) {
        if (!productService.productExistsByName(productName))
            return "Product does not exist";

        Product product = productService.getProductByName(productName).get();
        int stock = product.getStock();
        if (stock < productQuantity)
            return "Product is out of stock";
        double price = product.getPrice();
        // item already in cart?
        CartItem cartItem = cartItemRepository.findByProductId(product.getId());

        if (cartItem == null) {
            cartItem = new CartItem();
            cartItem.setProductId(product.getId());
            cartItem.setProductName(productName);
            cartItem.setQuantity(productQuantity);
        }
        else
            cartItem.setQuantity(cartItem.getQuantity() + productQuantity);
        cartItem.setPrice(cartItem.getQuantity() * price);
        cartItemRepository.save(cartItem);

        return productQuantity + " units of " + productName + " has been added to the cart";
    }

    @Tool(name = "removeFromCart", description = "remove the given product from the cart")
    public String removeFromCart(String productName) {
        if (!productService.productExistsByName(productName))
            return "Product does not exist";
        Product product = productService.getProductByName(productName).get();
        cartItemRepository.deleteByProductId(product.getId());
        return productName + " has been deleted from the cart";
    }

    @Tool(name = "getCartItem", description = "get all the details of given product in the cart")
    public CartItemDTO getCartItem(@ToolParam String productName) {
        CartItem cartItem = cartItemRepository.findByProductName(productName);
        if (cartItem == null) return null;
        return CartItemEntityToDTOConverter.convert(cartItem);
    }

    @Tool(name = "getEveryItemInCart", description = "Retrieve details of every item in the cart")
    public List<CartItemDTO> getEveryItemInCart() {
        List<CartItemDTO> cartItemDTOs = new ArrayList<>();
        cartItemRepository.findAll().stream()
                .forEach(cartItem ->
                        cartItemDTOs.add(CartItemEntityToDTOConverter
                                .convert(cartItem)));
        return cartItemDTOs;
    }

    @Tool(name = "getTotalPrice", description = "calculate and get total price of all the items in the cart")
    public double getTotalPrice() {
        return cartItemRepository.findAll().stream()
                .mapToDouble(CartItem::getPrice)
                .sum();
    }

}
