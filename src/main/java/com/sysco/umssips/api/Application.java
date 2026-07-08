package com.sysco.umssips.api;

import com.sysco.ifg.auth.annotation.EnableIfgAuthorization;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * Spring Boot application entry point.
 * Starts the UMS SIPS API service.
 */
@SpringBootApplication
@EnableIfgAuthorization
@EnableCaching
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

