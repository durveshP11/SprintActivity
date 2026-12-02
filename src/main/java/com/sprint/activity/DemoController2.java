package com.sprint.activity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController2 {

    @GetMapping("/demo2")
    public String demo(){
        return "Hello World";
    }

}
