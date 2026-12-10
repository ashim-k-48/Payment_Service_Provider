package com.azha.firstapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MathController {

    private static final Logger logger = LoggerFactory.getLogger(MathController.class);

    // Addition endpoint
    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        int sum = a + b;
        logger.info("Addition of {} and {} is {}", a, b, sum);
        return sum;
    }
}
