package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.dto.LoginDTO;
import com.lightlife.dto.RegisterDTO;
import com.lightlife.entity.User;
import com.lightlife.vo.LoginVO;

public interface UserService extends IService<User> {
    LoginVO login(LoginDTO loginDTO);
    LoginVO register(RegisterDTO registerDTO);
    User getUserInfo(Long userId);
    void updateUserInfo(User user);
    void updatePassword(Long userId, String oldPassword, String newPassword);
}