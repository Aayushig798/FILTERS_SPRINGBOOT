package com.example.demo.Filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;


//@Component
//@Order(2)
public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req =  (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String token = req.getParameter("token");
        if(token==null || !token.equals("12345")){
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            res.getWriter().write(
                    "{\n" +
                            "    \"message\":\"USER NOT AUTHORIZED\"\n" +
                            "}"
            );
            return;
        }
        chain.doFilter(request, response);

    }
}
