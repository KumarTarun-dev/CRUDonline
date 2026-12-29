package com.crud.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class welcome {

    @GetMapping("/welcome")
    public String getMethodName() {
        return "Hello ye mene banaya";
    }
    
}
