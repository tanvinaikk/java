package com.deutsche.deutsche.configuration;

import com.deutsche.deutsche.DB;
import com.deutsche.deutsche.DevData;
import com.deutsche.deutsche.ProdDB;
import org.modelmapper.ModelMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    @ConditionalOnProperty(name = "project.mode", havingValue = "production")
    public DB getProdDBBean() {
        return new ProdDB();
    }

    //  Creates ambiguity without conditional - 2 beans for same AppConfig
    @Bean
    @ConditionalOnProperty(name = "project.mode", havingValue = "development")
    public DB getDevDBBean() {
            return new DevData();
    }

    @Bean
    public ModelMapper getModelMapper() {
        return new ModelMapper();
    }


}
