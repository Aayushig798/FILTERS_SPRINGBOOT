package com.example.demo.Filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

//@Component
public class ResponseBodyFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        ContentCachingResponseWrapper wrapperResponse = new ContentCachingResponseWrapper(res);
        chain.doFilter(request, wrapperResponse);
        byte[] originalBodyBytes = wrapperResponse.getContentAsByteArray();
        String originalBody = new String(originalBodyBytes);
        String modifiedBody = """
                {
                "originalResponse" : %s,
                "appName" : "STUDENT MANAGEMENT SYSTEM"
                }
                """.formatted(originalBody);
        wrapperResponse.resetBuffer();
        wrapperResponse.getWriter().write(modifiedBody);
        wrapperResponse.copyBodyToResponse();

    }
}
