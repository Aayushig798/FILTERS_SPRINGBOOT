package com.example.demo;

import com.example.demo.interceptors.AuthenticationInterceptor;
import com.example.demo.interceptors.AuthorizationInterceptor;
import com.example.demo.interceptors.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    public LoggingInterceptor loggingInterceptor;
    public AuthenticationInterceptor authenticationInterceptor;
    public AuthorizationInterceptor authorizationInterceptor;

    public WebConfig(LoggingInterceptor loggingInterceptor,
                     AuthenticationInterceptor authenticationInterceptor,
                     AuthorizationInterceptor authorizationInterceptor
                     ){
        this.loggingInterceptor=loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.authorizationInterceptor = authorizationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loggingInterceptor)
                        .addPathPatterns("/api/*");
        registry.addInterceptor(authenticationInterceptor)
                        .addPathPatterns("/api/**")
                        .excludePathPatterns("/api/login","/api/public");
        registry.addInterceptor(authorizationInterceptor);
    }
}

