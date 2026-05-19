package com.magasin.magasin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.magasin")
@EnableJpaRepositories(basePackages = "com.magasin.repository")
@EntityScan(basePackages = "com.magasin.model")
public class MagasinApplication {
    public static void main(String[] args) {
        SpringApplication.run(MagasinApplication.class, args);
    }
}