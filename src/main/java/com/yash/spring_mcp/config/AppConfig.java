package com.yash.spring_mcp.config;

import com.yash.spring_mcp.tools.ProductMcpService;
import com.yash.spring_mcp.tools.ShoppingCartMCPService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AppConfig {
    @Bean
    public List<ToolCallback> toolCallbacks(ShoppingCartMCPService shoppingCartMCPService, ProductMcpService productMcpService) {
        return List.of(ToolCallbacks.from(shoppingCartMCPService, productMcpService));
    }
}
