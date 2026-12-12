package org.example.Configuration;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@SpringBootApplication
@Configuration
public class Config {

    @Bean
    public User user(){
        return new User("刘浩云");
    }

    @Bean
    public Pet pet(){
        return new Pet("张诗琪");
    }
}
