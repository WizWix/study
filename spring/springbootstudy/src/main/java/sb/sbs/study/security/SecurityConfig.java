package sb.sbs.study.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
  @Bean
  public RoleHierarchy roleHierarchy() {
    return RoleHierarchyImpl.fromHierarchy("ROLE_ADMIN > ROLE_MEMBER");
  }

  @Bean
  @Order(1)
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.securityMatcher("/security/**")
        .csrf(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/security/admin/**").hasRole("ADMIN")
            .requestMatchers("/security/member/**").hasRole("MEMBER")
            .requestMatchers("/security", "/security/login", "/security/access_denied").permitAll()
            .anyRequest().authenticated()
        )
        .formLogin(form -> form
            .loginPage("/security/login")
            .loginProcessingUrl("/security/login_proc")
            .defaultSuccessUrl("/security", true)
            .permitAll()
        )
        .exceptionHandling(ex -> ex.accessDeniedPage("/security/access_denied"))
        .httpBasic(Customizer.withDefaults());
    return http.build();
  }
}
