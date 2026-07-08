package com.sysco.ifg.auth.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AuthRestConfig {

    @Value("${auth.introspection.connect-timeout-ms:3000}")
    private int connectTimeoutMs;

    @Value("${auth.introspection.read-timeout-ms:5000}")
    private int readTimeoutMs;

    @Bean
    @ConditionalOnProperty(name = "auth.introspection.mode", havingValue = "remote")
    @ConditionalOnMissingBean(RestTemplate.class)
    public RestTemplate authRestTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(connectTimeoutMs);
        factory.setReadTimeout(readTimeoutMs);
        return new RestTemplate(factory);
    }
}

