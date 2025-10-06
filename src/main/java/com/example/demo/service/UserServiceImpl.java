package com.example.demo.service;


import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleService roleService;


    public UserServiceImpl(UserRepository userRepository, RoleService roleService) {
        this.userRepository = userRepository;
        this.roleService = roleService;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public boolean saveUser(String firstname, String lastname, String email, byte age, String password, List<Long> roles) {
        userRepository.save(new User(firstname, lastname, email, age, password, roleService.roleIdsToRole(roles)));
        return true;
    }


    public User findById(Long id) throws EntityNotFoundException {
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Пользователь с id=" + id + " не найден"));
    }

    @Override
    public boolean updateUser(Long id, String firstname, String lastname, byte age, String email, String password, List<Long> roles) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            user.setFirstname(firstname);
            user.setLastname(lastname);
            user.setAge(age);
            user.setEmail(email);
            if (password != null && !password.isEmpty()) {
                user.setPassword(password);
            }
            user.setRoles(roles.stream().map(roleService::findById).collect(Collectors.toSet()));
            userRepository.save(user);
        }

        return false;
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
