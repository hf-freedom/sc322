package com.minesafety.controller;

import com.minesafety.common.Result;
import com.minesafety.entity.User;
import com.minesafety.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public Result<List<User>> getAllUsers() {
        return Result.success(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable String id) {
        return Result.success(userService.getUserById(id));
    }

    @PostMapping("/login")
    public Result<User> login(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        User user = userService.login(username, password);
        if (user == null) {
            return Result.error("用户名或密码错误");
        }
        return Result.success(user);
    }

    @GetMapping("/inspectors")
    public Result<List<User>> getInspectors(@RequestParam(required = false) Boolean highRiskQualified) {
        return Result.success(userService.getInspectors(highRiskQualified != null && highRiskQualified));
    }

    @GetMapping("/safety-manager")
    public Result<User> getSafetyManager() {
        return Result.success(userService.getSafetyManager());
    }

    @PostMapping
    public Result<User> createUser(@RequestBody User user) {
        return Result.success(userService.createUser(user));
    }

    @PutMapping("/{id}")
    public Result<User> updateUser(@PathVariable String id, @RequestBody User user) {
        user.setId(id);
        return Result.success(userService.updateUser(user));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
        return Result.success();
    }
}
