package com.servicegee.multitenancy.web;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import com.servicegee.multitenancy.config.MultitenancyProperties;
import com.servicegee.multitenancy.context.TenantContext;
import com.servicegee.multitenancy.db.TenantSchemaValidator;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class TenantRequestFilter extends OncePerRequestFilter {

    private final TenantTokenService tokenService;
    private final MultitenancyProperties properties;
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    public TenantRequestFilter(TenantTokenService tokenService, MultitenancyProperties properties) {
        this.tokenService = tokenService;
        this.properties = properties;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        List<String> publicPaths = properties.getPublicPaths();
        return publicPaths != null && publicPaths.stream().anyMatch(pattern -> pathMatcher.match(pattern, path));
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        try {
            String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                String schema = tokenService.extractSchema(token, properties.getJwtSchemaClaim());

                if (schema != null && !schema.isBlank()) {
                    TenantSchemaValidator.validate(schema);
                    TenantContext.setTenant(schema);
                }
            }

            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}