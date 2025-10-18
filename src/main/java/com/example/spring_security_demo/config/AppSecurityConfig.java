package com.example.spring_security_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {

   /* Client
   ↓
    Tomcat (Servlet Container)
   ↓
    Spring Security Filters (optional) // Filters are applied before DispatcherServlet
   ↓
    DispatcherServlet (Front Controller)
   ↓
    HandlerMapping → Interceptors → Controller// Interceptors are applied after DispatcherServlet and around Controller(preHandle and postHandle)
   ↓
    Service → Repository
   ↑
    Response flows back the same path*/

    /*Handler Interceptors (Optional)
    Implemented via HandlerInterceptor.
    Pre-processing:
    preHandle() → before controller executes
    Post-processing:
    postHandle() → after controller, before view renders
    afterCompletion() → after view renders*/

    /*
    Spring security configures Form-Login Auth as default if no config provided
     */

    /*
    Configure HTTP Basic Authentication(Browser pops-up and ask to provide the username & password
    Test it better in Postman -> Authorization -> Basic Auth option to understand the behaviour
    if we don't give username/password it throws 401(Unauthorized) from postman
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf->csrf.disable());
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/data").permitAll() //Makes the endpoint public without any authentication
                        .requestMatchers("/data").hasAnyRole("USER","ADMIN") //Makes the endpoint authenticated with the users any of the USER,ADMIN role
                        .requestMatchers("/controlledData").hasAnyRole("ADMIN") //Makes the endpoint authenticated with the users having only ADMIN role
                        .requestMatchers("/secure").denyAll() //Makes the /secure endpoint deny all the requests
                        .anyRequest().authenticated() //Makes any other request authenticates apart from above criteria
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    /*
    Configure Form-Based Authentication
    Form-Based Authentication - Session-based authentication with CSRF protection enabled
     */
    /*@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf->csrf.disable());
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults());

        return http.build();
    }*/

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withDefaultPasswordEncoder()
                .username("user_abhiram")
                .password("password")
                .roles("USER")
                .build();

        UserDetails user1 = User.withDefaultPasswordEncoder()
                .username("admin_abhiram")
                .password("password")
                .roles("USER","ADMIN")
                .build();
        return new InMemoryUserDetailsManager(user,user1);
    }

}
