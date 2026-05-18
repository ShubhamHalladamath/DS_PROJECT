package com.DS.Addition.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")

public class Add {

    @GetMapping("/add")
    public int add(@RequestParam("a") int a, @RequestParam("b") int b) {
        return a + b;
    }

}
