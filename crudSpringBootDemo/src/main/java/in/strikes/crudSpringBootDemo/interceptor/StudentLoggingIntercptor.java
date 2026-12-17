package in.strikes.crudSpringBootDemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;


@Component
public class StudentLoggingIntercptor implements HandlerInterceptor {
    @Override
    public boolean  preHandle(HttpServletRequest request,
                              HttpServletResponse response,
                              Object handler) throws IOException {

        System.out.println("Incoming..... request");

        System.out.println("HTTP Method "+request.getMethod());
        System.out.println("Request URI"+request.getRequestURI());
        System.out.println("Request Paramters"+request.getQueryString());
        System.out.println("client IP"+request.getRemoteAddr());
        System.out.println("token Method "+request.getHeader("token"));

        if(handler instanceof HandlerMethod handlerMethod){
            System.out.println("Controller"+handlerMethod.getBeanType().getName());
            System.out.println("Controller"+handlerMethod.getMethod());
        }
        return true;
    }

}
