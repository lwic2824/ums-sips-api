package com.sysco.ifg.auth.service.impl;

import com.sysco.ifg.auth.model.IntrospectionResult;
import com.sysco.ifg.auth.service.IntrospectionService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@ConditionalOnProperty(name = "auth.introspection.mode", havingValue = "remote")
public class RemoteIntrospectionServiceImpl implements IntrospectionService {

    private final RestTemplate authRestTemplate;
    private final String introspectionUrl;

    public RemoteIntrospectionServiceImpl(
            RestTemplate authRestTemplate,
            @Value("${auth.introspection.url}") String introspectionUrl) {
        this.authRestTemplate = authRestTemplate;
        this.introspectionUrl = introspectionUrl;
    }

    @Override
    @Cacheable(value = "introspection", key = "#token")
    public IntrospectionResult introspect(String token) {
        return authRestTemplate.postForObject(
                introspectionUrl,
                new TokenRequest(token),
                IntrospectionResult.class);
    }

    record TokenRequest(String token) {}
}

