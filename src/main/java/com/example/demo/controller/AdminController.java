package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.model.UserEditDto;
import com.example.demo.service.RoleService;
import com.example.demo.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;


@Controller
@RequestMapping("/admin")
public class AdminController {
    private final UserService userService;
    private final RoleService roleService;
    private final Logger logger = LoggerFactory.getLogger(AdminController.class);


    public AdminController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping
    public String showAdminPanel() {
        return "admin/pages/panel";
    }

    @PostMapping(value = "/api/addUser", produces = MediaType.APPLICATION_JSON_VALUE)
    public String createUser(@RequestParam String firstname, @RequestParam String lastname, @RequestParam String email, @RequestParam byte age, @RequestParam String password, @RequestParam List<Long> roles, Model model) {
        logger.info("Received create user request: {}", email);
        if (userService.saveUser(firstname, lastname, email, age, password, roles)) {
            model.addAttribute("status", "success");
        } else {
            model.addAttribute("status", "failed");
        }
        return "jsonView";

    }

    @GetMapping(value = {"/api/user-info/{id}"}, produces = MediaType.APPLICATION_JSON_VALUE)
    public String getUserData(@PathVariable Long id, Model model) {
        model.addAttribute("user", new UserEditDto(userService.findById(id)));
        return "jsonView";
    }


    @PatchMapping(value = "/api/edit-user/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public String updateUser(@PathVariable Long id, @RequestParam String firstname, @RequestParam String lastname, @RequestParam byte age, @RequestParam String email, @RequestParam String password, @RequestParam List<Long> roles, Model model) {
        logger.info("Received update user request: {}", email);
        if (userService.updateUser(id, firstname, lastname, age, email, password, roles)) {
            model.addAttribute("status", "success");
        } else {
            model.addAttribute("status", "failed");
        }
        return "jsonView";
    }


    @GetMapping(value = "/api/roles", produces = MediaType.APPLICATION_JSON_VALUE)
    public String getAllRoles(Model model) {
        model.addAttribute("data", roleService.findAll());
        return "jsonView";
    }

    @GetMapping(value = "/api/users", produces = MediaType.APPLICATION_JSON_VALUE)
    public String getAllUsers(Model model) {
        model.addAttribute("data", userService.findAll());
        return "jsonView";
    }

    @GetMapping(value = "/api/current-user", produces = MediaType.APPLICATION_JSON_VALUE)
    public String getCurrentUser(@AuthenticationPrincipal User user, Model model) {
        model.addAttribute(userService.findById(user.getId()));
        return "jsonView";
    }


    @DeleteMapping("/api/delete-user/{id}")
    public String deleteUser(@PathVariable("id") Long id, Model model) {
        userService.deleteUser(id);
        model.addAttribute("status", "success");
        return "jsonView";
    }
}
