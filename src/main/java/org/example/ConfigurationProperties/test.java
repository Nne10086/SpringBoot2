package org.example.ConfigurationProperties;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class test {
    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Config.class);
        Car car = run.getBean("car" , Car.class);
        System.out.println(car);

    }
}
