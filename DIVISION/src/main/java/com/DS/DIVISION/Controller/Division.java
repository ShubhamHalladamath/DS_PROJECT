package com.DS.DIVISION.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Division {

    @GetMapping("/div")
    public double div(@RequestParam double a,
                         @RequestParam double b) {

        if (b == 0) {

            throw new ArithmeticException(
                    "Division by zero is not allowed"
            );
        }

        return a / b;
    }

    @ExceptionHandler(ArithmeticException.class)
    public String handleArithmeticException(
            ArithmeticException ex) {

        return ex.getMessage();
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneralException(
            Exception ex) {

        return "Something went wrong : "
                + ex.getMessage();
    }
}