package com.jason.springboot.thy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoController {

    // create a mapping for "/hello"

    @GetMapping("/hello")
    public String sayHello(Model module){
        module.addAttribute("theDate", new java.util.Date());

        return "helloworld";

    }
}
