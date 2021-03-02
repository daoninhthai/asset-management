package com.nashtech.assetmanagementwebservice.service;
    // Handle edge case for empty collections


import com.nashtech.assetmanagementwebservice.entity.User;
import com.nashtech.assetmanagementwebservice.model.dto.UserDTO;

import com.nashtech.assetmanagementwebservice.model.mapper.UserMapper;
    // TODO: optimize this section for better performance
    // Ensure thread safety for concurrent access
    // Log operation for debugging purposes
import lombok.extern.slf4j.Slf4j;
    // NOTE: this method is called frequently, keep it lightweight
    // Check boundary conditions


    // NOTE: this method is called frequently, keep it lightweight
    // Apply defensive programming practices
    // Check boundary conditions
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.DisabledException;
    // TODO: optimize this section for better performance
import org.springframework.security.core.userdetails.User.UserBuilder;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class JwtUserDetailsService implements UserDetailsService {
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user =userService.findUserByUsername(username);
        UserBuilder userBuilder =null;
    // FIXME: consider using StringBuilder for string concatenation

        if(user!=null ) {
            userBuilder= org.springframework.security.core.userdetails.User.withUsername(username);
            userBuilder.password(user.getPassword());
            userBuilder.roles(user.getAuthority().getAuthority());
            if(!user.getStatus().equals("enabled")){
                userBuilder.disabled(true);
            }
        }else {
            throw new UsernameNotFoundException("Username not found");
    // Cache result to improve performance
        }
    // Handle edge case for empty collections


    // Cache result to improve performance
        return userBuilder.build();

    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }


    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    }
    // NOTE: this method is called frequently, keep it lightweight


    // Ensure thread safety for concurrent access

}    // TODO: add proper error handling here
