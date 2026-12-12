package org.example.Hello_SpringBoot;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  //告诉springboot这是一个spring应用（标注）
public class hello {    //类似于componentscan开启扫描，默认扫描本包
    public static void main(String[] args) {
        SpringApplication.run(hello.class , args);  //spring应用启动
    }
}
