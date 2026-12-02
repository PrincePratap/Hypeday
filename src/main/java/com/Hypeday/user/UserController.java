package com.Hypeday.user;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private  final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public record CreateUserRequest(
            @NotBlank(message = "Phone is required")
            @Pattern(regexp = "^\\+91[6-9]\\d{9}$", message = "Enter a valid Indian phone number")
            String phone,

            @Size(max = 50, message = "Name is too long")
            String name
    ) {}

    @PostMapping
    public User create(@RequestBody CreateUserRequest req ){
        return userService.createUser(req.phone, req.name);
    }

}
