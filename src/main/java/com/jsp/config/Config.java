package com.jsp.config;

import com.jsp.model.Student;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan(basePackages = "com.jsp")
@PropertySource(value = "app.properties")
public class Config {

//    @Bean(value = "student")
//    @Scope(value = "prototype")
//    public Student student(){
//        return new Student();

//    }
}


