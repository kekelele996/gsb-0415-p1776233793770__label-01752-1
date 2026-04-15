package com.petadoption.controller;

import com.petadoption.common.BusinessException;
import com.petadoption.common.Result;
import com.petadoption.dto.LoginDTO;
import com.petadoption.dto.RegisterDTO;
import com.petadoption.dto.UserUpdateDTO;
import com.petadoption.entity.User;
import com.petadoption.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result<User> register(@Valid @RequestBody RegisterDTO dto) {
        User user = userService.register(dto);
        return Result.success(user);
    }

    @PostMapping("/login")
    public Result<User> login(@Valid @RequestBody LoginDTO dto, HttpSession session) {
        User user = userService.login(dto);
        session.setAttribute("userId", user.getId());
        session.setAttribute("user", user);
        return Result.success(user);
    }

    @GetMapping("/info")
    public Result<User> info(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(401, "请先登录");
        }
        User user = userService.getById(userId);
        return Result.success(user);
    }

    @PutMapping("/update")
    public Result<User> update(@Valid @RequestBody UserUpdateDTO dto, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(401, "请先登录");
        }
        User user = userService.updateProfile(userId, dto);
        return Result.success(user);
    }

    @PostMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.invalidate();
        return Result.success();
    }
}
