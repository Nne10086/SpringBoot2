package org.example.Lombok;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data  //简化getter，setter方法
@NoArgsConstructor  //简化无参构造器
@AllArgsConstructor  //简化全参构造器
@ToString  //简化toString方法
@ConfigurationProperties(prefix = "cat")  //自动装配
public class Cat {
    private String name;
    private int age;
}
