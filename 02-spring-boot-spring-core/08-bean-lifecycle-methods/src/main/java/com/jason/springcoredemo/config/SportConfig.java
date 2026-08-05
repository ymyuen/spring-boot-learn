package com.jason.springcoredemo.config;

import com.jason.springcoredemo.common.Coach;
import com.jason.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("aquatid")
    public Coach swimCoach(){
        return new SwimCoach();
    }
}
