package com.sysco.ifg.auth.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sysco.ifg.auth.model.IntrospectionResult;
import com.sysco.ifg.auth.model.error.AuthErrorResponse;
import com.sysco.ifg.auth.service.IntrospectionService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class JwtAuthorizationFilter extends OncePerRequestFilter {

    private static final String BEARER_PREFIX = "Bearer ";

    private final IntrospectionService introspectionService;
    private final ObjectMapper objectMapper;

    public JwtAuthorizationFilter(IntrospectionService introspectionService, ObjectMapper objectMapper) {
        this.introspectionService = introspectionService;
        this.objectMapper = objectMapper;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (!StringUtils.hasText(authHeader) || !authHeader.startsWith(BEARER_PREFIX)) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(BEARER_PREFIX.length());

        try {
            IntrospectionResult result = introspectionService.introspect(token);

            if (!result.isActive()) {
                writeError(response, HttpStatus.UNAUTHORIZED, "AUTH-401", "Token is not active");
                return;
            }

            List<SimpleGrantedAuthority> authorities = new ArrayList<>();
            if (result.getRoles() != null) {
                result.getRoles().forEach(role -> authorities.add(new SimpleGrantedAuthority("ROLE_" + role)));
            }
            if (result.getPermissions() != null) {
                result.getPermissions().forEach(perm -> authorities.add(new SimpleGrantedAuthority(perm)));
            }

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(result.getUsername(), null, authorities);
            SecurityContextHolder.getContext().setAuthentication(authentication);

            filterChain.doFilter(request, response);
        } catch (Exception ex) {
            writeError(response, HttpStatus.UNAUTHORIZED, "AUTH-401", "Token validation failed: " + ex.getMessage());
        }
    }

    private void writeError(HttpServletResponse response, HttpStatus status, String code, String message)
            throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        objectMapper.writeValue(response.getWriter(), AuthErrorResponse.of(code, message));
    }
}

