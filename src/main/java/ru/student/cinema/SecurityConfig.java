package ru.student.cinema;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    InMemoryUserDetailsManager users(@Value("${app.password}") String password) {
        var user = User.withUsername("admin")
                .password("{bcrypt}" + new BCryptPasswordEncoder().encode(password))
                .roles("USER").build();
        return new InMemoryUserDetailsManager(user);
    }

    @Bean
    SecurityFilterChain security(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(rules -> rules
                .requestMatchers("/style.css", "/app.js", "/city.png", "/emblem.svg", "/error").permitAll());
        http.authorizeHttpRequests(rules -> rules.anyRequest().authenticated());
        http.formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/", true).permitAll());
        http.logout(logout -> logout.logoutSuccessUrl("/login?logout"));
        return http.build();
    }
}
