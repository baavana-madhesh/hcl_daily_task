package com.example.assignment9.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public String process(String name) {
        // Do not log request bodies or confidential values.
        logger.debug("Processing demo request");
        logger.info("Demo request processed successfully");
        return "Request processed for " + name;
    }

    public void simulateFailure() {
        throw new IllegalStateException("Simulated service failure for logging demonstration");
    }
}
