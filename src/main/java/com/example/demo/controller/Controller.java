package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @RequestMapping("/")
    public String home (){
        return "Welcome to Teena's World";
    }

    @RequestMapping("/about")
    public String about(){
        return  "Hey , It's me Teena";
    }
}
