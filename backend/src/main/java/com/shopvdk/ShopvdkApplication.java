package com.shopvdk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ShopvdkApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShopvdkApplication.class, args);
    }
}
