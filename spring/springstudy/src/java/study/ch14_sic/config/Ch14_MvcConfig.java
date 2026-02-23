package study.ch14_sic.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
import study.ch14_sic.interceptor.Ch14_AuthCheckInterceptor;


@Configuration
@EnableWebMvc
public class Ch14_MvcConfig implements WebMvcConfigurer {
  @Override
  public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
    configurer.enable();
  }

  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    registry.addInterceptor(ch14_AuthCheckInterceptor())
        .addPathPatterns("/study/14/edit/**")
        .excludePathPatterns("/study/14/edit/help/**");
  }

  @Override
  public void addViewControllers(ViewControllerRegistry registry) {
    registry.addViewController("/study/14/main").setViewName("study/14/main");
  }

  @Bean
  public Ch14_AuthCheckInterceptor ch14_AuthCheckInterceptor() {
    return new Ch14_AuthCheckInterceptor();
  }
}
