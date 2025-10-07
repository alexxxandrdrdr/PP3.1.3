package com.example.demo.service;


import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, RoleService roleService, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public boolean saveUser(String firstname, String lastname, String email, byte age, String plainPassword, List<Long> rolesIds) {
        Set<Role> roles = roleService.roleIdsToRole(rolesIds);
        String password = passwordEncoder.encode(plainPassword);
        userRepository.save(new User(firstname, lastname, email, age, password, roles));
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
                user.setPassword(passwordEncoder.encode(password));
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
