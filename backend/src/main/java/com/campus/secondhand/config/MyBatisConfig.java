package com.campus.secondhand.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.campus.secondhand.mapper")
public class MyBatisConfig {
}