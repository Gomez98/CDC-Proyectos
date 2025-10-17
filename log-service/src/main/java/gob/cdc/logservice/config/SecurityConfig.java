package gob.cdc.logservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    JwtVerifier jwtVerifier(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.issuer:}") String iss,
            @Value("${jwt.audience:}") String aud) {
        return new JwtVerifier(secret, iss, aud);
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http, JwtVerifier verifier) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // si usas cookie y SameSite=None, habilita CSRF con doble submit token
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(reg -> reg
                        .requestMatchers("/auth/**", "/actuator/health").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(new JwtAuthFilter(verifier), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
