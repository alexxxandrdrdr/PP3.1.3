package com.example.demo.service;

import com.example.demo.model.User;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;


public interface UserService {
    List<User> findAll();

    boolean saveUser(String firstname, String lastname, String email, byte age, String password, List<Long> roles);

    User findById(Long id) throws EntityNotFoundException;

    boolean updateUser(Long id, String firstname, String lastname, byte age, String email, String password, List<Long> roles);

    void deleteUser(Long id);
}
