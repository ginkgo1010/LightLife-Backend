package com.lightlife.vo;

import lombok.Data;

import java.util.Map;

@Data
public class LoginVO {
    private Long id;
    private String username;
    private String nickname;
    private String phone;
    private String avatar;
    private String role;
    private Map<String, Boolean> permissions;
    private String token;
}