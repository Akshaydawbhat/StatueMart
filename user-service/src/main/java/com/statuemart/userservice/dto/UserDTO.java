package com.statuemart.userservice.dto;

import com.statuemart.userservice.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private String email;
    private String name;
    private String role;
    private boolean enabled;
    private LocalDateTime createdAt;
    private LocalDateTime lastLogin;

    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String postalCode;
    private String country;

    // Manual mapping constructor
    public UserDTO(User user) {
        this.email = user.getEmail();
        this.name = user.getName();
        this.role = user.getRole();
        this.enabled = user.isEnabled();
        this.createdAt = user.getCreatedAt();
        this.lastLogin = user.getLastLogin();
        this.addressLine1 = user.getAddressLine1();
        this.addressLine2 = user.getAddressLine2();
        this.city = user.getCity();
        this.state = user.getState();
        this.postalCode = user.getPostalCode();
        this.country = user.getCountry();
    }

    // Optional lightweight constructor
    public UserDTO(String email, String name, String role) {
        this.email = email;
        this.name = name;
        this.role = role;
    }
}