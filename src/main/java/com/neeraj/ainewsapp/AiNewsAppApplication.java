package com.neeraj.ainewsapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class AiNewsAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiNewsAppApplication.class, args);
    }

}
