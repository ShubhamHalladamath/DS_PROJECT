package com.DS.MULTIPLICATION.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Multiply {


    @GetMapping("/multiply")
    public int Multiply(@RequestParam("a") int a, @RequestParam("b") int b) {
        return a*b;
    }
}
