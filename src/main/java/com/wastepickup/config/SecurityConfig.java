package com.wastepickup.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.csrf(csrf -> csrf.disable())
			.authorizeHttpRequests(auth -> auth
				// Public endpoints
				.requestMatchers(HttpMethod.POST, "/auth/register", "/auth/login").permitAll()
				.requestMatchers("/", "/index.html", "/app.js", "/css/**", "/js/**", "/static/**").permitAll()
				// User endpoints - require ROLE_USER
				.requestMatchers("/user/**").hasRole("USER")
				.requestMatchers("/users/profile").hasRole("USER")
				.requestMatchers(HttpMethod.PUT, "/users/profile").hasRole("USER")
				.requestMatchers(HttpMethod.POST, "/users/change-password").hasRole("USER")
				// Admin endpoints - require ROLE_ADMIN
				.requestMatchers("/admin/**").hasRole("ADMIN")
				// All other requests require authentication
				.anyRequest().authenticated()
			)
			.httpBasic(Customizer.withDefaults());

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}