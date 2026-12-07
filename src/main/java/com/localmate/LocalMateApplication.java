package com.localmate;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan({ "com.localmate.mapper", "com.localmate.ai.mapper" })
@SpringBootApplication
public class LocalMateApplication {

    public static void main(String[] args) {
        SpringApplication.run(LocalMateApplication.class, args);
    }

}
