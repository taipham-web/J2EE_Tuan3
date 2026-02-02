package book.bookshop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()  // Cho phép tất cả request không cần đăng nhập
            )
            .csrf(csrf -> csrf.disable())  // Tắt CSRF protection
            .formLogin(form -> form.disable())  // Tắt form login
            .httpBasic(basic -> basic.disable());  // Tắt HTTP Basic authentication
        
        return http.build();
    }
}
