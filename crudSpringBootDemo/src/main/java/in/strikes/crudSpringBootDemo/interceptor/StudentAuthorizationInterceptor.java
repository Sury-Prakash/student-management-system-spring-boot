package in.strikes.crudSpringBootDemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
@Component
public class StudentAuthorizationInterceptor implements HandlerInterceptor {

    @Override
    public boolean  preHandle(HttpServletRequest request,
                              HttpServletResponse response,
                              Object handler) throws IOException {

        String userRole=request.getHeader("x-user-role");

        if(userRole !=null && !userRole.equals("ADMIN")){
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setContentType("applocation/josn");

            response.getWriter().write("{\n" +
                    "    \"message\":\"you are not Authorized\"\n" +
                    "}");
            return false;
        }
        return true;
        }
    }
