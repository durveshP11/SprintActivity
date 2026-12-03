package com.sprint.activity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PranayController {

    @GetMapping("/pranay")
    public String pranay(){
        return "Hi , this side is Pranay. Testing for the pranay endpoint.";
    }

}