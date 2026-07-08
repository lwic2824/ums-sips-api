package com.sysco.ifg.auth.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.sysco.ifg.auth.model.error.AuthErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;

import static org.assertj.core.api.Assertions.assertThat;

class SecurityExceptionHandlerTest {

    private SecurityExceptionHandler handler;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        handler = new SecurityExceptionHandler(objectMapper);
    }

    @Test
    void commence_shouldReturn401() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        AuthenticationException ex = new org.springframework.security.authentication.BadCredentialsException("Unauthorized");

        handler.commence(request, response, ex);

        assertThat(response.getStatus()).isEqualTo(401);
        AuthErrorResponse body = objectMapper.readValue(response.getContentAsString(), AuthErrorResponse.class);
        assertThat(body.getCode()).isEqualTo("AUTH-401");
    }

    @Test
    void handle_shouldReturn403() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        AccessDeniedException ex = new AccessDeniedException("Forbidden");

        handler.handle(request, response, ex);

        assertThat(response.getStatus()).isEqualTo(403);
        AuthErrorResponse body = objectMapper.readValue(response.getContentAsString(), AuthErrorResponse.class);
        assertThat(body.getCode()).isEqualTo("AUTH-403");
    }
}


