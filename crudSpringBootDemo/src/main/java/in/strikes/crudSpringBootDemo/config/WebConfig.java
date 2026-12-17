package in.strikes.crudSpringBootDemo.config;


import in.strikes.crudSpringBootDemo.interceptor.StudentAuthenticationInterceptor;
import in.strikes.crudSpringBootDemo.interceptor.StudentAuthorizationInterceptor;
import in.strikes.crudSpringBootDemo.interceptor.StudentLoggingIntercptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private StudentLoggingIntercptor studentLoggingIntercptor;
    private StudentAuthenticationInterceptor studentAuthenticationInterceptor;
    private StudentAuthorizationInterceptor studentAuthorizationInterceptor;

 public WebConfig(StudentLoggingIntercptor studentLoggingIntercptor,
                 StudentAuthenticationInterceptor studentAuthenticationInterceptor,
                  StudentAuthorizationInterceptor studentAuthorizationInterceptor){

        this.studentLoggingIntercptor=studentLoggingIntercptor;
        this.studentAuthenticationInterceptor=studentAuthenticationInterceptor;
        this.studentAuthorizationInterceptor=studentAuthorizationInterceptor;

    }
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(studentLoggingIntercptor)
                .order(1);

        registry.addInterceptor(studentAuthenticationInterceptor)
                .order(2);

        registry.addInterceptor(studentAuthorizationInterceptor)
                .order(3);

    }

}
