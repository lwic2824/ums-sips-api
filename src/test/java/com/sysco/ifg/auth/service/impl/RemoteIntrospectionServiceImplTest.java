package com.sysco.ifg.auth.service.impl;

import com.sysco.ifg.auth.model.IntrospectionResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RemoteIntrospectionServiceImplTest {

    @Mock
    private RestTemplate authRestTemplate;

    private RemoteIntrospectionServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new RemoteIntrospectionServiceImpl(authRestTemplate, "http://localhost:8082/introspect");
    }

    @Test
    void introspect_shouldReturnResult() {
        IntrospectionResult expected = IntrospectionResult.builder()
                .active(true)
                .username("user@example.com")
                .build();
        when(authRestTemplate.postForObject(
                eq("http://localhost:8082/introspect"),
                any(),
                eq(IntrospectionResult.class)))
                .thenReturn(expected);

        IntrospectionResult result = service.introspect("some-token");

        assertThat(result).isNotNull();
        assertThat(result.isActive()).isTrue();
        assertThat(result.getUsername()).isEqualTo("user@example.com");
    }
}
