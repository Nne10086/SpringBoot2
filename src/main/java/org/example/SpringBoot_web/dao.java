package org.example.SpringBoot_web;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class dao {

    @RequestMapping("/Nne")
    public String fangfa(){
        return "你好，张诗琪";
    }
}
