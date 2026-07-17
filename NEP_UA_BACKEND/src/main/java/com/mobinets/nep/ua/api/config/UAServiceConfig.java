package com.mobinets.nep.ua.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mobinets.nep.ua.api.UAService;
import com.mobinets.nep.ua.api.rest.UAServiceRestImpl;

@Configuration
public class UAServiceConfig {
    @Bean
    public UAService uaService() {
        return new UAServiceRestImpl();
    }
}

