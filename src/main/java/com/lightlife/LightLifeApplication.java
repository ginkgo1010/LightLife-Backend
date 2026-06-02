package com.lightlife;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.lightlife.mapper")
public class LightLifeApplication {

    public static void main(String[] args) {
        SpringApplication.run(LightLifeApplication.class, args);
    }

}