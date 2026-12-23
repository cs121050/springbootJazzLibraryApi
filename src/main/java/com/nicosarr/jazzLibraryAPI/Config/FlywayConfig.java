package com.nicosarr.jazzLibraryAPI.Config;

import org.springframework.boot.autoconfigure.flyway.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlywayConfig {

    @Bean
    public FlywayMigrationStrategy flywayMigrationStrategy() {
        return flyway -> {
            //flyway.repair(); //if you have done changes that contedict with the existing migrations, consider them valid and overwrite.
            flyway.migrate();
        };
    }
}