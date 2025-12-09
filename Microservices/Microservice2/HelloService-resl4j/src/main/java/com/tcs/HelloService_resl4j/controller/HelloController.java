package com.tcs.HelloService_resl4j.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/service")
public class HelloController {

    @Value("${spring.application.name}")
    String str;

    @Autowired
    Environment environment;

    @GetMapping("/props")
    public String Welcome(){
        String port=
                environment.getProperty("server.port");
        return "Programming Microservice @ " +port + "Application name ->" +str;
    }

    @GetMapping("/status")
    public  String status(){
        return "Up and Running->>>";
    }
    @GetMapping("/")
    public  String status2(){
        return "Status2 Up and Running->>>";
    }
}
