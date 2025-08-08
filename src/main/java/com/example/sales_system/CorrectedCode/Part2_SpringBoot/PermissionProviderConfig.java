package com.example.sales_system.CorrectedCode.Part2_SpringBoot;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class PermissionProviderConfig {

    @Bean
    @Scope("prototype")
    public HomePermissionProvider homePermissionProvider() {
        return new HomePermissionProvider();
    }
}
