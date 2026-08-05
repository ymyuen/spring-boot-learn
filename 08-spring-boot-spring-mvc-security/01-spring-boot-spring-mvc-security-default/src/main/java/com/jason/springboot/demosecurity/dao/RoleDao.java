package com.jason.springboot.demosecurity.dao;

import com.jason.springboot.demosecurity.entity.Role;

import java.util.List;

public interface RoleDao {
    List<Role> findRolesByUserId(String userId, String defaultRoleName);
}
