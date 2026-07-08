package com.sysco.umssips.api.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "app.datasource")
public class DataSourcePropertiesConfig {

    private boolean routingEnabled = false;

    private EndpointProperties writer = new EndpointProperties();
    private EndpointProperties reader = new EndpointProperties();

    @Getter
    @Setter
    public static class EndpointProperties {
        private String url;
        private String username;
        private String password;
        private String driverClassName = "org.postgresql.Driver";
    }
}

