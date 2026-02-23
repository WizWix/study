package sb.sbs.study.jpa.blog;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import sb.sbs.study.jpa.blog.service.UserDetailService;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class BlogSecurityConfig {
  private final UserDetailService service;
  private final PasswordEncoder passwordEncoder;

  @Bean
  @Order(2)
  public SecurityFilterChain blogSecurityFilterChain(HttpSecurity http) throws Exception {
    var builder = http.getSharedObject(AuthenticationManagerBuilder.class);
    builder.userDetailsService(service).passwordEncoder(passwordEncoder);
    var manager = builder.build();

    http.securityMatcher("/s/blog/**")
        .authenticationManager(manager)
        .csrf(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/s/blog/new", "/s/blog/delete/**").authenticated()
            .requestMatchers("/s/blog/**", "/s/api/blog/user").permitAll()
            .anyRequest().permitAll()
        )
        .formLogin(form -> form
            .loginPage("/s/blog/login")
            .loginProcessingUrl("/s/blog/login_proc")
            .usernameParameter("email")
            .defaultSuccessUrl("/s/blog", true)
        )
        .logout(logout -> logout
            .logoutUrl("/s/blog/logout_proc")
            .logoutSuccessUrl("/s/blog/logout")
        );

    return http.build();
  }
}
