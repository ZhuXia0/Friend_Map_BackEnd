package com.crush.weixin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @Author: ywk
 * @Date: 2025-2-27
 * version 1.0
 */
@SpringBootApplication
@MapperScan("com.crush.weixin.mapper")
public class SpringBootWeixin {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootWeixin.class);
    }
}
