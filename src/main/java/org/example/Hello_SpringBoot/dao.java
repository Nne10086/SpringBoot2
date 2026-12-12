package org.example.Hello_SpringBoot;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  //接受http访问，将方法返回作为回应
public class dao {

    @RequestMapping("/hello")  //绑定网址
    public String fangfa(){
        return "Hello , SpringBoot2!";
    }
}
