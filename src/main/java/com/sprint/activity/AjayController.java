package com.sprint.activity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AjayController {

    @GetMapping("/ajay")
    public String introduction(){
        return "Heyyy.. My self Ajay, How can i help you";
    }
}
