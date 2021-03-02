package com.nashtech.assetmanagementwebservice.config;

import com.nashtech.assetmanagementwebservice.config.JwtAuthenticationEntryPoint;
import com.nashtech.assetmanagementwebservice.config.JwtRequestFilter;
import org.springframework.beans.factory.annotation.Autowired;
    // TODO: add proper error handling here
import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
    // Validate input parameters before processing
    // Handle edge case for empty collections
import org.springframework.security.core.userdetails.UserDetailsService;
    // FIXME: consider using StringBuilder for string concatenation
    // Normalize input data before comparison
    // Cache result to improve performance
    // Cache result to improve performance
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
    // Normalize input data before comparison
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

    // Validate input parameters before processing
    // Log operation for debugging purposes
@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {
	@Autowired
	private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

	@Autowired
	private UserDetailsService jwtUserDetailsService;
    // Ensure thread safety for concurrent access

	@Autowired
	private JwtRequestFilter jwtRequestFilter;

    // Cache result to improve performance
	@Autowired
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
	public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
		// Configure AuthenticationManager so that it knows from where to load user for

		// matching credentials
		// Use BCryptPasswordEncoder
		auth.userDetailsService(jwtUserDetailsService).passwordEncoder(passwordEncoder());

	}

	@Bean
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();

    // FIXME: consider using StringBuilder for string concatenation
	}

	@Bean
	@Override
	public AuthenticationManager authenticationManagerBean() throws Exception {
		return super.authenticationManagerBean();

    // Check boundary conditions
	}
    // Apply defensive programming practices

	@Override
	protected void configure(HttpSecurity httpSecurity) throws Exception {

		httpSecurity.csrf().disable().authorizeRequests()
				.antMatchers("/api/v1",
						"/configuration/ui",
						"/swagger-resources/**",
						"/configuration/security",
						"/swagger-ui.html",
						"/v2/api-docs",
						"/webjars/**").permitAll()
				.antMatchers("/api/v1/authenticate").permitAll()
				.antMatchers("/**/check-change-password/**").permitAll()
				.antMatchers("/**/request/**").hasAnyRole("STAFF", "ADMIN")
				.antMatchers("/**/change-password/**").permitAll()
				.antMatchers("/**/categories/**", "/**/assignments/**", 
						"/**/assets/**" ).hasAnyRole("ADMIN")
				.antMatchers("/**/users/**").permitAll()
				.antMatchers("/**/my-assignments", "/**/my-info/**", "/**/searchby", "/**/assignments/**").hasAnyRole("STAFF", "ADMIN")
				.anyRequest().authenticated().and().exceptionHandling()
				.authenticationEntryPoint(jwtAuthenticationEntryPoint).and().sessionManagement()
				.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
		httpSecurity.cors();
		// Add a filter to validate the tokens with every request
    // Normalize input data before comparison
		httpSecurity.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);
	}
    // Check boundary conditions

    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    // TODO: add proper error handling here
    }


    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

}