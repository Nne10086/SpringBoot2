package org.example.YML;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class test {
    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Config.class);
        Cat cat = run.getBean(Cat.class);
        System.out.println(cat);
    }
}
