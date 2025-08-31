package me.ajay.spring_security.config;

import me.ajay.spring_security.service.ImplUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

// Request workflow
// client -> filter_chain -> servlet_dispatcher -> actual controller (requested)
// Security config class handles the filter chain. eg. username_password authentication, csrf etc.

@Configuration
@EnableWebSecurity // Tells spring boot to do filter chaining through this custom config security class.
public class SecurityConfig {

    @Autowired
    private ImplUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable()) // Disabling csrf token.
                .authorizeHttpRequests(request -> request.anyRequest().authenticated()) // Applying authentication
//                .formLogin(Customizer.withDefaults()) // default login form.
                .httpBasic(Customizer.withDefaults()) // REST API, json response.
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // prevents csrf attack.

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance()); // no encoding.
        provider.setUserDetailsService(userDetailsService);
        return provider;
    }

    // Telling spring to use our defined users/userDetailsService method.
//    @Bean
//    public UserDetailsService userDetailsService() {
//
//        UserDetails user1 = User
//                .withDefaultPasswordEncoder()
//                .username("tanjiro")
//                .password("t@123")
//                .roles("USER")
//                .build();
//
//        UserDetails user2 = User
//                .withDefaultPasswordEncoder()
//                .username("inoske")
//                .password("i@123")
//                .roles("USER")
//                .build();
//
//        return new InMemoryUserDetailsManager(user1, user2); // Spring's memory manager stores user data temporarily.
//    }
}
