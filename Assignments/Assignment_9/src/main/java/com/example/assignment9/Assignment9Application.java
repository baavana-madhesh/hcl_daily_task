package com.example.assignment9;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Assignment9Application {
    private static final Logger logger = LoggerFactory.getLogger(Assignment9Application.class);
    public static void main(String[] args) {
        SpringApplication.run(Assignment9Application.class, args);
        logger.info("Assignment 9 Logging and Monitoring application started");
    }
}
