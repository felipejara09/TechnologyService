package com.example.technology.application.config;

import com.example.technology.domain.api.TechnologyServicePort;
import com.example.technology.domain.spi.TechnologyPersistencePort;
import com.example.technology.domain.usecase.TechnologyUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasesConfig {

        @Bean
        public TechnologyServicePort technologyServicePort(
                TechnologyPersistencePort technologyPersistencePort ) {
                return new TechnologyUseCase(technologyPersistencePort);
        }
}
