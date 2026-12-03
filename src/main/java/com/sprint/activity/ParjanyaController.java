package com.sprint.activity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ParjanyaController {

    @GetMapping("/demoParjanya")
    public String demo(){
        return "Hello World!! I am Parjanya Mukherjee";
    }

}
