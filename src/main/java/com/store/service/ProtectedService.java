package com.store.service;

import com.store.entity.UserRole;
import com.store.util.JwtUtil;
import com.store.util.RoleValidator;

public class ProtectedService {

//    Method that required Admin role

    public  String adminOnlyMethod(String token){
        if(!JwtUtil.validateToken(token)){
            return "Invalid Token !";
        }
        if(!RoleValidator.hasRole(token, UserRole.ADMIN)){
            return "Access denied Admin role required";
        }
        return "Welcome Admin ! you have access admin only contents";
    }

//    Method that required Either Admin or Editor

    public  String adminOrEditorMethod(String token){
        if(!JwtUtil.validateToken(token)){
            return "Invalid token";

        }
        if(!RoleValidator.hasAnyRole(token, java.util.List.of(UserRole.ADMIN,UserRole.ADMIN))){
            return" Access denied! Admin and Editor role required";
        }
        return "Welcome! Admin / Editor user content";

    }


    public String userMethod(String token) {
        if (!JwtUtil.validateToken(token)) {
            return "❌ Invalid token!";
        }

        return "✅ Welcome " + JwtUtil.extractUsername(token) + "! General user content.";
    }




}
