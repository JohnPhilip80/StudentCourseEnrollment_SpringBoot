package edu.cca.john.cse.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import edu.cca.john.cse.jwt.JwtFilter;
import edu.cca.john.cse.serviceimpl.AppUserDetailsService;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.beans.factory.annotation.Autowired;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Autowired private AppUserDetailsService appUserDetailsService;
	@Autowired private JwtFilter jwtFilter;
	@Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		return http
				.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/api/courses/**").hasRole("ADMIN")
						.requestMatchers("/api/enrollments/**").hasRole("STUDENT")
						.requestMatchers("/api/auth/**").permitAll()
						.anyRequest().authenticated())
				.httpBasic(withDefaults())
				.sessionManagement(sess-> sess
						.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
				.build();
	}
	@Bean AuthenticationManager authenticationManager(
			AuthenticationConfiguration config) throws Exception{
		return config.getAuthenticationManager();
	}
	@Bean PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
