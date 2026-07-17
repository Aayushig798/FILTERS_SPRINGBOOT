package com.example.demo;

import com.example.demo.interceptors.AuthenticationInterceptor;
import com.example.demo.interceptors.AuthorizationInterceptor;
import com.example.demo.interceptors.LoggingInterceptor;
import com.example.demo.interceptors.TimeCompletionInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    public LoggingInterceptor loggingInterceptor;
    public AuthenticationInterceptor authenticationInterceptor;
    public AuthorizationInterceptor authorizationInterceptor;
    public TimeCompletionInterceptor timeCompletionInterceptor;

    public WebConfig(LoggingInterceptor loggingInterceptor,
                     AuthenticationInterceptor authenticationInterceptor,
                     AuthorizationInterceptor authorizationInterceptor,
                     TimeCompletionInterceptor timeCompletionInterceptor
                     ){
        this.loggingInterceptor=loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.authorizationInterceptor = authorizationInterceptor;
        this.timeCompletionInterceptor = timeCompletionInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loggingInterceptor)
                        .addPathPatterns("/api/*").order(4);
        registry.addInterceptor(authenticationInterceptor)
                        .addPathPatterns("/api/**")
                        .excludePathPatterns("/api/login","/api/public")
                .order(2);
        registry.addInterceptor(authorizationInterceptor).order(3);
        registry.addInterceptor(timeCompletionInterceptor)
                .order(1);
    }
}

