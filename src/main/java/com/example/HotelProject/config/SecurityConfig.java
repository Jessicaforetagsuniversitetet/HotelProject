package com.example.HotelProject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

//configuration för säkerheten och inloggningen
@Configuration
public class SecurityConfig {

    //skapar användare i minnet
    @Bean
    public InMemoryUserDetailsManager users() {

        UserDetails user = User.withDefaultPasswordEncoder()
                .username("user")
                .password("1234")
                .roles("USER")
                .build();

        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("admin123")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    //säkerhetsregler
    @Bean
    public SecurityFilterChain filter(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        //USER och ADMIN får se rum
                        .requestMatchers(HttpMethod.GET, "/api/rooms")
                        .hasAnyRole("USER", "ADMIN")

                        //USER och ADMIN får skapa bokningar
                        .requestMatchers(HttpMethod.POST, "/api/bookings")
                        .hasAnyRole("USER", "ADMIN")

                        //bara ADMIN får se alla bokningar
                        .requestMatchers(HttpMethod.GET, "/api/bookings")
                        .hasRole("ADMIN")

                        //bara ADMIN får radera bokningar
                        .requestMatchers(HttpMethod.DELETE, "/api/bookings/**")
                        .hasRole("ADMIN")

                        //alla andra requests kräver inloggning
                        .anyRequest().authenticated()
                )

                //använder basic authentication
                .httpBasic(withDefaults());

        return http.build();
    }
}