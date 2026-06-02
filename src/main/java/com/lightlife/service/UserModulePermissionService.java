package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.entity.UserModulePermission;

import java.util.List;
import java.util.Map;

public interface UserModulePermissionService extends IService<UserModulePermission> {
    
    List<UserModulePermission> getUserPermissions(Long userId);
    
    Map<String, Boolean> getPermissionMap(Long userId);
    
    void updatePermission(Long userId, String moduleCode, Integer isEnabled);
    
    void initUserPermissions(Long userId);
}
