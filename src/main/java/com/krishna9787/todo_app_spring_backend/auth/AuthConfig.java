package com.krishna9787.todo_app_spring_backend.auth;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.krishna9787.todo_app_spring_backend.users.MyUserService;

@Configuration
//@EnableWebSecurity
public class AuthConfig {
	
//	@Autowired
//	private MyUserService userService;
	
//	
//	public AuthConfig(UserService userService) {
//		super();
//		this.userService = userService;
//	}

	@Bean
	public SecurityFilterChain securityConfig(HttpSecurity http) throws Exception{
		http
			.authorizeHttpRequests(requests -> 
				requests
				.requestMatchers("/users/signup", "/h2-console/**").permitAll()
				.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
				.anyRequest().authenticated())
			.httpBasic(Customizer.withDefaults())
//			.authenticationManager(authenticationManager())
//			.formLogin(form -> form.disable())
			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//			.cors(cors -> cors.configurationSource(corsConfigurationSource()))
			.csrf(CsrfConfigurer::disable)
			.headers((headers) -> headers
					.frameOptions(FrameOptionsConfig::sameOrigin)
//					.contentSecurityPolicy(csp -> csp.policyDirectives("default-src 'self'; object-src 'none'; img-src 'self'; script-src 'self'; base-uri 'self'; connect-src 'self' http://localhost:3000; style-src 'unsafe-inline'; require-trusted-types-for 'script'"))
					);
				
//		
		return http.build();
	}
	
//    @Bean
//    public CorsConfigurationSource corsConfigurationSource() {
//        CorsConfiguration configuration = new CorsConfiguration();
//        configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000")); // Allow your React app's origin
//        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
//        configuration.setAllowedHeaders(Arrays.asList("*"));
//        configuration.setAllowCredentials(true); // Needed for cookies/sessions
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", configuration);
//        return source;
//    }

    @Bean
    public PasswordEncoder passwordEncoder() {
    	System.out.println("Inside Password encoder");
    	return new BCryptPasswordEncoder();
    }
    
//    @Bean
//    public AuthenticationManager authenticationManager() {
//    	System.out.println("Inside custom Auth Manager");
//    	DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userService);
//    	daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
//    	
//    	return new ProviderManager(daoAuthenticationProvider);
//    }
	
	
}
