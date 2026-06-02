package com.lightlife.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lightlife.entity.UserModulePermission;
import com.lightlife.mapper.UserModulePermissionMapper;
import com.lightlife.service.UserModulePermissionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserModulePermissionServiceImpl extends ServiceImpl<UserModulePermissionMapper, UserModulePermission> implements UserModulePermissionService {

    private static final List<String> ALL_MODULES = Arrays.asList(
            "dashboard", "bill", "body", "calendar", "user"
    );

    @Override
    public List<UserModulePermission> getUserPermissions(Long userId) {
        LambdaQueryWrapper<UserModulePermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserModulePermission::getUserId, userId);
        return this.list(wrapper);
    }

    @Override
    public Map<String, Boolean> getPermissionMap(Long userId) {
        List<UserModulePermission> permissions = getUserPermissions(userId);
        
        Map<String, Boolean> permissionMap = new HashMap<>();
        for (String module : ALL_MODULES) {
            permissionMap.put(module, false);
        }
        
        for (UserModulePermission permission : permissions) {
            permissionMap.put(permission.getModuleCode(), permission.getIsEnabled() == 1);
        }
        
        return permissionMap;
    }

    @Override
    @Transactional
    public void updatePermission(Long userId, String moduleCode, Integer isEnabled) {
        LambdaQueryWrapper<UserModulePermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserModulePermission::getUserId, userId)
               .eq(UserModulePermission::getModuleCode, moduleCode);
        
        UserModulePermission permission = this.getOne(wrapper);
        if (permission != null) {
            permission.setIsEnabled(isEnabled);
            this.updateById(permission);
        } else {
            permission = new UserModulePermission();
            permission.setUserId(userId);
            permission.setModuleCode(moduleCode);
            permission.setIsEnabled(isEnabled);
            this.save(permission);
        }
    }

    @Override
    @Transactional
    public void initUserPermissions(Long userId) {
        for (String module : ALL_MODULES) {
            LambdaQueryWrapper<UserModulePermission> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(UserModulePermission::getUserId, userId)
                   .eq(UserModulePermission::getModuleCode, module);
            
            if (this.count(wrapper) == 0) {
                UserModulePermission permission = new UserModulePermission();
                permission.setUserId(userId);
                permission.setModuleCode(module);
                permission.setIsEnabled(1);
                this.save(permission);
            }
        }
    }
}
