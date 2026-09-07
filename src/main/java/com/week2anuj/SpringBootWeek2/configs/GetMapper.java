package com.week2anuj.SpringBootWeek2.configs;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GetMapper {

    @Bean
    public ModelMapper getModeMapper(){
        return new ModelMapper();
    }

}
