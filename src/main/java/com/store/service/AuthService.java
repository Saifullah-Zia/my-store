package com.store.service;

import com.store.entity.User;
import com.store.entity.UserRole;
import com.store.util.JwtUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AuthService {

    private  static final Map<String, User> users = new HashMap<>();

    static {
//        initialize some sample users
        users.put("admin", new User("admin","admin123",
                List.of(UserRole.ADMIN)));

        users.put("user", new User("user","user123",
                List.of(UserRole.USER)));
        users.put("Editor", new User("Editor","Editor123",
            List.of(UserRole.EDITOR)));
    }


    //    Authenticate User and Return Jwt Token
    public  String authenticate(String username, String password){
        User user =users.get(username);

        if (user !=null && user.getPassword().equals(password)){
            return JwtUtil.generateToken(user);
        }
        return null;
    }

//    Get user by username
    public  User getUser(String username){
        return  users.get(username);

    }
}
