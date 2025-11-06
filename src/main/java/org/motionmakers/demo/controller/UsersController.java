package org.motionmakers.demo.controller;


import lombok.AllArgsConstructor;
import org.motionmakers.demo.model.Users;
import org.motionmakers.demo.service.UsersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/users")
@AllArgsConstructor
public class UsersController {
    private final UsersService usersService;

    //getallusers, getuserbyid, updateUserById, DeleteUserById

    @GetMapping // http://localhost:8080/api/users
    public List<Users> getAllUsers(){
        return usersService.getAllUsers();
    }

    @GetMapping(path = "{userId}")
    public Users getUserById(@PathVariable("userId")Long id){
        return usersService.getUsersById(id);
    }

    @PutMapping(path = "{userId}")
    public Users updateUserById(@PathVariable("userId")Long id, @RequestBody Users user){
        return usersService.updateUserById(id, user);
    }


    @DeleteMapping(path = "{userId}")
    public Users deleteUserById(@PathVariable("userId")Long id){
        return usersService.deleteUserById(id);
    }

}
