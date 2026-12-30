package com.example.assignment9.controller;

import com.example.assignment9.dto.DemoRequest;
import com.example.assignment9.service.DemoService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LoggingController {
    private static final Logger logger = LoggerFactory.getLogger(LoggingController.class);
    private final DemoService demoService;

    public LoggingController(DemoService demoService) { this.demoService = demoService; }

    @GetMapping("/hello")
    public String hello() {
        logger.info("Hello endpoint accessed");
        return "Hello! SLF4J logging is working.";
    }

    @PostMapping("/demo")
    public String createDemo(@Valid @RequestBody DemoRequest request) {
        logger.info("Demo request received");
        return demoService.process(request.name());
    }

    @GetMapping("/demo/failure")
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String simulateFailure() {
        try {
            demoService.simulateFailure();
            return "This response should not be reached.";
        } catch (IllegalStateException exception) {
            logger.error("Demo operation failed", exception);
            throw exception;
        }
    }
}
