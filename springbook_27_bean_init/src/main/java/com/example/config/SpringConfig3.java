package com.example.config;

import com.example.bean.Dog;
import com.example.bean.DogFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan({"com.example.bean", "com.example.config"})
public class SpringConfig3 {

    @Bean
    public Dog dog() {
        return new Dog();
    }

    @Bean
    public DogFactoryBean dogFactoryBean() {
        return new DogFactoryBean();
    }
}
