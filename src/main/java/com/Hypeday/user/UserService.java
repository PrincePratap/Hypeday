package com.Hypeday.user;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private  final  UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String phone, String name) {
        if (userRepository.existsByPhone(phone)) {           // rule: no duplicates
            throw new RuntimeException("Phone already registered");
        }
        User user = new User(phone);
        user.setName(name);
        return userRepository.save(user);                     // INSERT into users
    }


}
