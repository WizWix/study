package study.ch15_json.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.servlet.config.annotation.DefaultServletHandlerConfigurer;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import study.ch15_json.interceptor.Ch15_AuthCheckInterceptor;


@Configuration
@EnableWebMvc
@PropertySource("classpath:application.properties")
public class Ch15_MvcConfig implements WebMvcConfigurer {
  @Bean
  public Ch15_AuthCheckInterceptor ch15_AuthCheckInterceptor() {
    return new Ch15_AuthCheckInterceptor();
  }

  @Bean
  public ObjectMapper ch15_ObjectMapper() {
    return new ObjectMapper().disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
  }

  @Override
  public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
    configurer.enable();
  }
}
