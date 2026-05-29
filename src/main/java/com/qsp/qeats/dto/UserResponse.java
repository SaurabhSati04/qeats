package com.qsp.qeats.dto;

import com.qsp.qeats.entity.User;
import lombok.Data;

@Data
public class UserResponse {
    private int id;
    private String name;
    private String email;
    private String role;

    public UserResponse(User user){
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.role = user.getRole().name();

    }
}
