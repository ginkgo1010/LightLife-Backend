package com.lightlife.controller;

import com.lightlife.common.RequireAdmin;
import com.lightlife.common.Result;
import com.lightlife.dto.LoginDTO;
import com.lightlife.dto.RegisterDTO;
import com.lightlife.entity.User;
import com.lightlife.service.UserModulePermissionService;
import com.lightlife.service.UserService;
import com.lightlife.vo.LoginVO;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserModulePermissionService userModulePermissionService;

    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginDTO loginDTO) {
        try {
            LoginVO loginVO = userService.login(loginDTO);
            return Result.success(loginVO);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/register")
    public Result<LoginVO> register(@RequestBody RegisterDTO registerDTO) {
        try {
            LoginVO loginVO = userService.register(registerDTO);
            return Result.success(loginVO);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/logout")
    public Result<Void> logout() {
        return Result.success();
    }

    @GetMapping("/info")
    public Result<User> getUserInfo(HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            User user = userService.getUserInfo(userId);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/info")
    public Result<Void> updateUserInfo(@RequestBody User user, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            user.setId(userId);
            userService.updateUserInfo(user);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/password")
    public Result<Void> updatePassword(@RequestParam String oldPassword,
                                       @RequestParam String newPassword,
                                       HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            userService.updatePassword(userId, oldPassword, newPassword);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/list")
    @RequireAdmin
    public Result<Object> getUserList(HttpServletRequest request) {
        try {
            Object userList = userService.list();
            return Result.success(userList);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/permissions")
    public Result<Map<String, Boolean>> getUserPermissions(HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            Map<String, Boolean> permissions = userModulePermissionService.getPermissionMap(userId);
            return Result.success(permissions);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/permission/update")
    @RequireAdmin
    public Result<Void> updatePermission(@RequestParam Long userId,
                                         @RequestParam String moduleCode,
                                         @RequestParam Integer isEnabled,
                                         HttpServletRequest request) {
        try {
            userModulePermissionService.updatePermission(userId, moduleCode, isEnabled);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    // 删除用户
    @DeleteMapping("/{id}")
    @RequireAdmin
    public Result<Void> deleteUser(@PathVariable Long id) {
        try {
            userService.removeById(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 更新用户状态
    @PutMapping("/status/{id}")
    @RequireAdmin
    public Result<Void> updateUserStatus(@PathVariable Long id, @RequestParam Integer status) {
        try {
            User user = userService.getById(id);
            if (user != null) {
                user.setStatus(status);
                userService.updateById(user);
            }
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}