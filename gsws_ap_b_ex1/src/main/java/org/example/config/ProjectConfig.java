package org.example.config;

import org.example.Parrot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "main")
public class ProjectConfig{
    @Bean
    @Primary
    Parrot parrot1(){
        var p = new Parrot();
        p.setName("KoKo");
        return p;
    }

    @Bean
    Parrot parrot2(){
        var p = new Parrot();
        p.setName("Miki");
        return p;
    }

    @Bean("anotherParrot")
    Parrot parrot3(){
        var p = new Parrot();
        p.setName("Riki");
        return p;
    }

    @Bean(value = "bean1")
    String hello(){
        return "Hello";
    }

    @Bean(name = "bean2")
    Integer ten(){
        return 10;
    }
}