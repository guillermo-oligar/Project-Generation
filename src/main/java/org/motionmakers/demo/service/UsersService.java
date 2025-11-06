package org.motionmakers.demo.service;

import org.motionmakers.demo.model.Users;

import java.util.List;

public interface UsersService {

    //firma del metodo
    public List<Users> getAllUsers();

    //firma del metodo
    Users getUsersById(Long id);

    Users addUser(Users user);

    Users deleteUserById(Long id);

    Users updateUserById(Long id, Users updatedUser);

    boolean validateUser(Users user);
}
