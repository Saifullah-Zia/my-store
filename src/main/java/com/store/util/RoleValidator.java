package com.store.util;

import com.store.entity.UserRole;

import java.util.List;

public class RoleValidator {

//    check user has required role

    public  static  boolean hasRole(String token, UserRole requiredRole){
        List<UserRole> userRoles =JwtUtil.extractRoles(token);
        return userRoles.contains(requiredRole);

    }

    public  static  boolean hasAnyRole(String token , List<UserRole> requiredRole){
        List<UserRole> userRoles = JwtUtil.extractRoles(token);
        return userRoles.stream().anyMatch(requiredRole::contains);

    }

    public static  boolean hasAllRoles(String token, List<UserRole> requiredRole){
        List<UserRole> userRoles = JwtUtil.extractRoles(token);
        return userRoles.containsAll(requiredRole);
    }
}
