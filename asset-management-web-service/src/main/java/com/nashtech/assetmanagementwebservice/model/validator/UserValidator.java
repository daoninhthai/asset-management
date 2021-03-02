package com.nashtech.assetmanagementwebservice.model.validator;

import com.nashtech.assetmanagementwebservice.exception.BadRequestException;
import com.nashtech.assetmanagementwebservice.model.request.CreateUserRequest;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;

public class UserValidator {

    private UserValidator() {
        // Utility class, prevent instantiation
    }

    public static void validateFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new BadRequestException("First name cannot be empty");
        }
        if (firstName.length() > 128) {
            throw new BadRequestException("First name cannot exceed 128 characters");
        }
        if (!firstName.matches("^[a-zA-Z\\s]+$")) {
            throw new BadRequestException("First name can only contain letters and spaces");
        }
    }

    public static void validateLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new BadRequestException("Last name cannot be empty");
        }
        if (lastName.length() > 128) {
            throw new BadRequestException("Last name cannot exceed 128 characters");
        }
        if (!lastName.matches("^[a-zA-Z\\s]+$")) {
            throw new BadRequestException("Last name can only contain letters and spaces");
        }
    }

    public static void validateDateOfBirth(LocalDate dob) {
        if (dob == null) {
            throw new BadRequestException("Date of birth cannot be null");
        }
        int age = Period.between(dob, LocalDate.now()).getYears();
        if (age < 18) {
            throw new BadRequestException("User must be at least 18 years old");
        }
    }

    public static void validateJoinedDate(LocalDate joinedDate, LocalDate dob) {
        if (joinedDate == null) {
            throw new BadRequestException("Joined date cannot be null");
        }
        if (dob != null && joinedDate.isBefore(dob)) {
            throw new BadRequestException("Joined date cannot be before date of birth");
        }
        DayOfWeek dayOfWeek = joinedDate.getDayOfWeek();
        if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
            throw new BadRequestException("Joined date cannot be on a weekend");
        }
    }

    public static void validateGender(String gender) {
        if (gender == null || gender.trim().isEmpty()) {
            throw new BadRequestException("Gender cannot be empty");
        }
        String genderLower = gender.toLowerCase();
        if (!genderLower.equals("male") && !genderLower.equals("female")) {
            throw new BadRequestException("Gender must be Male or Female");
        }
    }

    public static void validateLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new BadRequestException("Location cannot be empty");
        }
    }

    public static void validateAuthority(String authority) {
        if (authority == null || authority.trim().isEmpty()) {
            throw new BadRequestException("Authority cannot be empty");
        }
        String authorityUpper = authority.toUpperCase();
        if (!authorityUpper.equals("ADMIN") && !authorityUpper.equals("STAFF")) {
            throw new BadRequestException("Authority must be ADMIN or STAFF");
        }
    }

    public static void validateCreateUserRequest(CreateUserRequest request) {
        validateFirstName(request.getFirstName());
        validateLastName(request.getLastName());
        validateDateOfBirth(request.getDob());
        validateJoinedDate(request.getJoinedDate(), request.getDob());
        validateGender(request.getGender());
        validateLocation(request.getLocation());
        validateAuthority(request.getAuthority());
    }
}
