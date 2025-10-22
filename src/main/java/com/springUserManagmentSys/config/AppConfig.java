package com.springUserManagmentSys.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Controller;

@Configuration
@ComponentScan(basePackages = "com.springUserManagmentSys",excludeFilters = @ComponentScan.Filter(Controller.class))
public class AppConfig {
}