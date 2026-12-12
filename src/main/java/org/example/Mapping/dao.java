package org.example.Mapping;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Nne")
public class dao {

    @GetMapping          //不加后缀，默认后缀就是类后缀，作为初始页面
    public String chushu(){
        return "这是初始页面";
    }

    @GetMapping("/get")
    public String get(){
        return "get方法,你好springboot2";
    }

    @PostMapping("/post")
    public String post(){
        return "post方法";
    }

    @GetMapping("/ispig")
    public String daan(){
        return "毋庸置疑，黑蛋";
    }

    @GetMapping("/{id}")
    public int a1(@PathVariable("id") int a){
        return a;
    }


}
