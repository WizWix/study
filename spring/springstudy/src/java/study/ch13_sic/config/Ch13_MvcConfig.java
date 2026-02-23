package study.ch13_sic.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
import study.ch13_sic.interceptor.Ch13_AuthCheckInterceptor;


@Configuration
@EnableWebMvc
public class Ch13_MvcConfig implements WebMvcConfigurer {
  @Override
  public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
    configurer.enable();
  }

  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    registry.addInterceptor(ch13_AuthCheckInterceptor())
        .addPathPatterns("/study/13/edit/**")
        .excludePathPatterns("/study/13/edit/help/**");
  }

  @Override
  public void addViewControllers(ViewControllerRegistry registry) {
    registry.addViewController("/study/13/main").setViewName("study/13/main");
  }

  @Bean
  public Ch13_AuthCheckInterceptor ch13_AuthCheckInterceptor() {
    return new Ch13_AuthCheckInterceptor();
  }
}
