package com.Hypeday.user.service;

import com.Hypeday.common.ApiException;
import com.Hypeday.user.repository.UserRepository;
import com.Hypeday.user.dto.UserDTO;
import com.Hypeday.user.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserDTO.UserResponse getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
        return UserDTO.UserResponse.from(user);
    }

    public UserDTO.UserResponse updateProfile(Long userId, UserDTO.UpdateProfileRequest req) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"User not found "));

        user.setName(req.name());
        user.setUsername(req.username());

        if (req.showBirthYear() != null) {          // only change it if the app sent it
            user.setShowBirthYear(req.showBirthYear());
        }
        user.setBirthday(req.birthday());
        user.setProfileCompleted(true);
        user.setUpdatedAt(Instant.now());

        return UserDTO.UserResponse.from(user);
    }
}