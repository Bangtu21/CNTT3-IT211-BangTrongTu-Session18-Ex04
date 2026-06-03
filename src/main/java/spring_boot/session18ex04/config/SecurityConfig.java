package spring_boot.session18ex04.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .anyRequest()
                        .authenticated()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails customer =
                User.withUsername("customer@gmail.com")
                        .password("{noop}123")
                        .roles("USER")
                        .build();

        UserDetails staff =
                User.withUsername("staff@gmail.com")
                        .password("{noop}123")
                        .roles("STAFF")
                        .build();

        UserDetails admin =
                User.withUsername("admin@gmail.com")
                        .password("{noop}123")
                        .roles("ADMIN")
                        .build();

        return new InMemoryUserDetailsManager(customer, staff, admin);
    }
}
