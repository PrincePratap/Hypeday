package com.Hypeday.user.dto;

import com.Hypeday.user.enums.BirthdayVisibility;
import com.Hypeday.user.entity.User;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;

public class UserDTO {

    // IN: what the app sends from the Register / Edit Profile screen
    public record UpdateProfileRequest(
            @NotBlank(message = "Name is required")
            @Size(max = 50, message = "Name is too long")
            String name,

            @NotBlank(message = "Username is required")
            String username,

            @NotNull(message = "Birthday is required")
            @Past(message = "Birthday must be in the past")
            LocalDate birthday,          // JSON: "2003-05-21"

            @Size(max = 150) String bio,
            String avatarUrl,            // optional
            String gender,
            Boolean showBirthYear,
            BirthdayVisibility birthdayVisibility
    ) {

    }



    // OUT: what the app sees. No fcmToken, role or status.
    public record UserResponse(
            Long id,
            String phone,
            String name,
            String username,
            String avatarUrl,
            String bio,
            LocalDate birthday,
            String city,
            String college,
            boolean showBirthYear,
            BirthdayVisibility birthdayVisibility ,
            boolean profileCompleted
    ) {
        // turns an entity into the response, so you write this only once
        public static UserResponse from(User u) {
            return new UserResponse(
                    u.getId(), u.getPhone(), u.getName(), u.getUsername(),
                    u.getAvatarUrl(), u.getBio(), u.getBirthday(),
                    u.getCity(), u.getCollege(), u.isShowBirthYear(),
                    u.getBirthdayVisibility(), u.isProfileCompleted());
        }
    }



        public record ContactSyncRequest(
                List<String> phoneNumbers
        ) {}

        public record ContactResponse(
                List<String> contacts
        ) {}


}