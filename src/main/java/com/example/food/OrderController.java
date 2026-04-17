package com.example.food;

import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {

    @GetMapping("/")
    public String home() {
        return "Food Delivery App Running";
    }

    @PostMapping("/order")
    public String placeOrder(@RequestParam String item) {
        return "Order placed for " + item;
    }
}