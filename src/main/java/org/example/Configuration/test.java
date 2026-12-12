package org.example.Configuration;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class  test {
    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Config.class);
        User user = run.getBean(User.class);
        System.out.println(user);
    }
}
