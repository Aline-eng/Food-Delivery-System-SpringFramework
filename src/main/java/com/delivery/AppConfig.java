package com.delivery;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.delivery")
public class AppConfig {
    
    @Bean
    public FoodOrder foodOrder() {
        return new FoodOrder("Aline", "Pizza");
    }
}
