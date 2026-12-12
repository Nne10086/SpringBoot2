package org.example.YML;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "cat")  //扫描property和yml配置文件
@Data  //get,set方法
@AllArgsConstructor  //全参构造器
@NoArgsConstructor  //无参构造器
@ToString
public class Cat {
    private String name;
    private int age;
    private String now;  //状态
}
