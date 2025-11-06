package org.motionmakers.demo.service;

import lombok.AllArgsConstructor;
import org.motionmakers.demo.model.Users;
import org.motionmakers.demo.repository.UsersRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@AllArgsConstructor
public class UsersServiceImpl implements UsersService, UserDetailsService {
    public UsersRepository usersRepository;
    public PasswordEncoder passwordEncoder;

    @Override
    public List<Users> getAllUsers() {
        return usersRepository.findAll();
    }

    @Override
    public Users getUsersById(Long id) {
        return usersRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("El usuario con el id " + id + " no existe.")
        );
    }

    @Override
    public Users addUser(Users user) {
        //1. Encriptar la contrase;a que viene del usuario
        String encryptedPassword = passwordEncoder.encode(user.getPassword());
        //2. Fijar la contrase;a encriptada al objeto del usuario.
        user.setPassword(encryptedPassword);
        return usersRepository.save(user);
    }

    @Override
    public Users deleteUserById(Long id) {
       Optional<Users> optionalUser = usersRepository.findById(id);
       if (optionalUser.isEmpty()) throw new IllegalArgumentException("El usuario con el id " + id + " no existe.");
       usersRepository.deleteById(id);
       return optionalUser.get();
    }

    @Override
    public Users updateUserById(Long id, Users updatedUser) {
        Optional<Users> optionalUser = usersRepository.findById(id);
        if (optionalUser.isEmpty()) throw new IllegalArgumentException("El usuario con el id " + id + " no existe.");
        Users originalInfo = optionalUser.get();
        if (updatedUser.getName() != null) originalInfo.setName(updatedUser.getName());
        if (updatedUser.getLastName() != null) originalInfo.setLastName(updatedUser.getLastName());
        if (updatedUser.getEmail() != null) originalInfo.setEmail(updatedUser.getEmail());
        if (updatedUser.getPassword() != null) originalInfo.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        return usersRepository.save(originalInfo);
    }

    @Override
    public boolean validateUser(Users user) {
        Optional<Users> optionalUser = usersRepository.findByEmail(user.getEmail());
        if (optionalUser.isEmpty())throw new IllegalArgumentException("El correo o la contraseña son incorrectos");
        //Comparamos las contraseñas. Primero la contraseña que viene en la petición, y luego la contraseña encriptada almacenada
        //en la bd
        return passwordEncoder.matches(user.getPassword(), optionalUser.get().getPassword());
    }
//spring security lo va a usar para hacer la carga de los usuarios.
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return usersRepository.findByEmail(email).orElseThrow(
                () -> new UsernameNotFoundException("No se encontró el usuario con el email " + email)
        );
    }
}
