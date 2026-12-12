package org.example.Json.xml;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@SpringBootApplication  //扫描
@Controller  //声明接受请求
@RequestMapping("/Json/xml")
public class daao {

    @ResponseBody  //返回HttpMessageConverter觉得适合的格式（xml）
    @GetMapping("/test")
    public Person test(){
        Person person = new Person();
        person.setName("刘浩云");
        person.setAge(19);
        return person;
    }

}
