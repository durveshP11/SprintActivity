package com.sprint.activity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController5 {

    @GetMapping("/rutuja")
    public String demo()
    {

        return "Hey, I am Rutuja.";

    }

}