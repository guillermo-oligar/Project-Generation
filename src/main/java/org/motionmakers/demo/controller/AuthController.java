package org.motionmakers.demo.controller;


import lombok.AllArgsConstructor;
import org.motionmakers.demo.model.Users;
import org.motionmakers.demo.service.UsersServiceImpl;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/auth")
@AllArgsConstructor
public class AuthController {
    private final UsersServiceImpl userService;


    @PostMapping(path = "/register") // http://localhost:8080/api/auth/register
    public Users registerUser(@RequestBody Users user){
        return userService.addUser(user);
    }

    @PostMapping(path = "/login")
    public boolean loginUser(@RequestBody Users user){
        return userService.validateUser(user);
    }
}
