package com.example.demo.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        System.out.println("Request method : " + request.getMethod());
        System.out.println("REQUEST URL : "  + request.getRequestURI());
        System.out.println("CLIENT IP:" + request.getRemoteAddr());
        System.out.println("Query Parameters : "+request.getQueryString());
        if(handler instanceof HandlerMethod handlerMethod){
            System.out.println("BEAN NAME : "+handlerMethod.getBeanType().getName());
            System.out.println("METHOD NAME : "+handlerMethod.getMethod().getName());
        }
        return true;
    }

//    @Override
//    public void postHandle(HttpServletRequest request,
//                           HttpServletResponse response,
//                           Object handler,
//                           @Nullable ModelAndView modelAndView)
//            throws Exception {
//        System.out.println("POST HANDLE CALLED");
//
//    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler, @Nullable Exception ex)
            throws Exception {
        System.out.println("RESPONSE STATUS : "+response.getStatus());
        System.out.println("AFTER COMPLETION CALLED");
    }
}


