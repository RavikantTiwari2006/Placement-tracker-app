package rkt.org.placementtrackers.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import rkt.org.placementtrackers.Service.CustomUserDetailsService;

@EnableWebSecurity
@EnableMethodSecurity
@Configuration
public class SecurityConfig {
    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }
@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
httpSecurity.csrf(csrf->csrf.disable())
        .userDetailsService(customUserDetailsService)
        .authorizeHttpRequests(auth-> auth
                .requestMatchers(HttpMethod.POST,"/api/company/**","/api/interview/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT,"/api/company/**","/api/interview/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE,"/api/company/**","/api/interview/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST,"/api/application/**").hasRole("CANDIDATE")
                .requestMatchers(HttpMethod.GET,"/api/company/**","/api/interview/**","/api/application/**").hasAnyRole("ADMIN","CANDIDATE")
                .requestMatchers("/api/register").permitAll()
                .anyRequest().authenticated())
        .httpBasic(Customizer.withDefaults());
    return httpSecurity.build();
}

@Bean
public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
}
}
