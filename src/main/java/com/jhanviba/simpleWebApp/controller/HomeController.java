package com.jhanviba.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @RequestMapping("/")
    public String greet() {
//        System.out.println("go to localhost:8080");
        return "Welcome to WebApp!!";
    }
}
