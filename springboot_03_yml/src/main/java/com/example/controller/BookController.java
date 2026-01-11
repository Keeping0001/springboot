package com.example.controller;

import com.example.MyDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class BookController {

    @Value("${country}")
    private String country1;

    @Value("${user.name}")
    private String name1;

    @Value("${users[0].age}")
    private int age1;

    @Value("${tempDir}")
    private String tempDir;

    @Value("${tempDir2}")
    private String tempDir2;

    // 使用自动装配获取所有配置信息
    @Autowired
    private Environment environment;

    @Autowired
    private MyDataSource dataSource;

    @GetMapping
    public String getById() {
        System.out.println("springboot 02 is running....");
        System.out.println("country1 = " + country1);
        System.out.println("name1 = " + name1);
        System.out.println("age1 = " + age1);
        System.out.println("tempDir = " + tempDir);
        System.out.println("tempDir2 = " + tempDir2);
        System.out.println("--------------------------");
        System.out.println(environment.getProperty("user.name"));
        System.out.println(environment.getProperty("users[0].age"));
        System.out.println("---------------------------");
        System.out.println(dataSource);
        System.out.println(dataSource.toString());
        System.out.println(dataSource.getDriver());
        return "springboot 02 is running....";
    }
}
