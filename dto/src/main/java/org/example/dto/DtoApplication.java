package org.example.dto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class DtoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DtoApplication.class, args);
    }

}
