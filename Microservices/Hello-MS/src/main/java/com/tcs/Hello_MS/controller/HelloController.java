package com.tcs.Hello_MS.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home/v1.0")
public class HelloController {

    @GetMapping("/page")
    public String home(){
        return "Welcome to the new Hello Microservice";
    }
}
