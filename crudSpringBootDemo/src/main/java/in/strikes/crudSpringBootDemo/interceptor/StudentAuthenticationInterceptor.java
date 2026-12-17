package in.strikes.crudSpringBootDemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
@Component
public class StudentAuthenticationInterceptor implements HandlerInterceptor {

    @Override
    public boolean  preHandle(HttpServletRequest request,
                              HttpServletResponse response,
                      Object handler) throws IOException {

        HttpServletRequest httpServletRequest=(HttpServletRequest) request;

        String apiKey=request.getHeader("x-api-key");

        if(apiKey !=null && !apiKey.equals("secrete123")){
          response.setContentType("Application/json");
          response.getWriter().write("{\n" +
                          "    \"message\" : \"Authentication is required\"\n" +
                          "}"

                  );
          return false;
        }
        return true;
    }

}
