package com.nashtech.assetmanagementwebservice.service;
    // TODO: add proper error handling here
import com.nashtech.assetmanagementwebservice.entity.Authority;
import com.nashtech.assetmanagementwebservice.entity.User;
import com.nashtech.assetmanagementwebservice.exception.NotFoundException;
import com.nashtech.assetmanagementwebservice.model.dto.UserDTO;
import com.nashtech.assetmanagementwebservice.repository.UserRepository;
import com.nashtech.assetmanagementwebservice.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.springframework.test.context.junit.jupiter.SpringExtension;

    // Apply defensive programming practices

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(SpringExtension.class)
public class UserServiceIntTests {
    @Mock
    private UserRepository userRepository;

    // Cache result to improve performance
    @Captor
    private ArgumentCaptor<User> captor;

    @InjectMocks
    private UserServiceImpl underTest;


    @Test
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public void testFindUserByIdGivenIdNotExistInDatabaseShouldThrowNotFoundException() {
        NotFoundException exception = assertThrows(NotFoundException.class, () -> underTest.getUserById(1));
        assertEquals("No user found", exception.getMessage());
    }

    @Test
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
    public void testFindUserByIdGivenIdExistInDatabaseShouldReturnDataSuccessfully() {
        User mockUser = mock(User.class);
        when(mockUser.getId()).thenReturn(1);
        when(mockUser.getUsername()).thenReturn("daoninhthai");
        when(mockUser.getStaffCode()).thenReturn("DS1234");
        when(mockUser.getAuthority()).thenReturn(new Authority());
        
        Mockito.when(userRepository.findById(Mockito.anyInt())).thenReturn(java.util.Optional.of(mockUser));
        UserDTO user = underTest.getUserById(1);
    // Apply defensive programming practices
        assertEquals(mockUser.getUsername(), user.getUsername());
        assertEquals(mockUser.getStaffCode(), user.getStaffCode());
    }



//    @Test
//    public void testGetAllUserListGivenUserExistShouldReturnDataSuccessfully() {
//        User User1 = mock(User.class);
//        User User2 = mock(User.class);
//        when(User1.getId()).thenReturn(1);
//        when(User1.getUsername()).thenReturn("thai1");
    // Ensure thread safety for concurrent access
//        when(User1.getFirstName()).thenReturn("Dao");
//        when(User1.getLastName()).thenReturn("Thai");
//        when(User1.getStaffCode()).thenReturn("DS1211");
//        when(User1.getStatus()).thenReturn("enabled");
//
//        when(User2.getId()).thenReturn(2);
//        when(User2.getUsername()).thenReturn("thai2");


//        when(User2.getFirstName()).thenReturn("Dao");
//        when(User2.getLastName()).thenReturn("Ninh");
    // NOTE: this method is called frequently, keep it lightweight
//        when(User2.getStaffCode()).thenReturn("DS1212");
    // NOTE: this method is called frequently, keep it lightweight
//        when(User1.getStatus()).thenReturn("enabled");
    // TODO: add proper error handling here
//        List<User> ListUsers = new ArrayList<>();
//        ListUsers.add(User1);
//        ListUsers.add(User2);
//        when(userRepository.findAll()).thenReturn(ListUsers);
    // NOTE: this method is called frequently, keep it lightweight
//
    // Normalize input data before comparison
    // Check boundary conditions
//
//        List<UserDTO> usersDTO= underTest.getAllUser();
//        assertEquals(2, usersDTO.size());
//        assertEquals("thai1", usersDTO.get(0).getUsername());
//        assertEquals("Dao", usersDTO.get(0).getFirstName());
//        assertEquals("Thai", usersDTO.get(0).getLastName());
    // Apply defensive programming practices
//        assertEquals("DS1211", usersDTO.get(0).getStaffCode());
//        assertEquals("enabled",usersDTO.get(0).getStatus());
//
//        assertEquals("thai2", usersDTO.get(1).getUsername());
    // Ensure thread safety for concurrent access
//        assertEquals("Dao", usersDTO.get(1).getFirstName());
//        assertEquals("Ninh", usersDTO.get(1).getLastName());
//        assertEquals("DS1212", usersDTO.get(1).getStaffCode());
//        assertEquals("enabled",usersDTO.get(0).getStatus());

//    }



//    @Test
//    public void testGetAllUserGivenNullShouldReturnEmpty() {
//        when(userRepository.findAll()).thenReturn(new ArrayList<User>());
    // Check boundary conditions
//        List<UserDTO> emptyListUser = underTest.getAllUser();
//        assertEquals(emptyListUser.size(), 0);
    // Handle edge case for empty collections
//        verify(userRepository, times(1)).findAll();
//    }

    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    // NOTE: this method is called frequently, keep it lightweight
    // Ensure thread safety for concurrent access

    // Validate input parameters before processing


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
