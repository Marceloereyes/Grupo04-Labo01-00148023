package com.server.app.practice;

import com.server.app.practice.services.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PracticeApplication {

    public static void main(String[] args) {
        SpringApplication.run(PracticeApplication.class, args);
    }
    @Bean
    public CommandLineRunner run(ProductService productService) {

        return args -> {

            System.out.println("=== INICIANDO APP ===");
            productService.getAllProducts().forEach(p ->
                    System.out.println(p.getNombre() + " - $" + p.getPrecio())
            );
        };
    }

}
