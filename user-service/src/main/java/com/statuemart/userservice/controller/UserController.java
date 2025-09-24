package com.statuemart.userservice.controller;

import com.statuemart.userservice.dto.UpdateUserRequest;
import com.statuemart.userservice.dto.UserDTO;
import com.statuemart.userservice.model.User;
import com.statuemart.userservice.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping("/me")
    public ResponseEntity<UserDTO> getCurrentUser(Authentication auth) {
        User user = userService.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserDTO dto = modelMapper.map(user, UserDTO.class);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/address")
    public ResponseEntity<UserDTO> updateAddress(@RequestBody UserDTO address, Authentication auth) {
        User user = userService.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setAddressLine1(address.getAddressLine1());
        user.setAddressLine2(address.getAddressLine2());
        user.setCity(address.getCity());
        user.setState(address.getState());
        user.setPostalCode(address.getPostalCode());
        user.setCountry(address.getCountry());

        User updated = userService.save(user);
        UserDTO dto = modelMapper.map(updated, UserDTO.class);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/update")
    public ResponseEntity<UserDTO> updateUser(@RequestBody UpdateUserRequest request, Authentication auth) {
        User user = userService.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (request.getName() != null) user.setName(request.getName());
        if (request.getPassword() != null) user.setPassword(userService.encodePassword(request.getPassword()));

        User updated = userService.save(user);
        UserDTO dto = modelMapper.map(updated, UserDTO.class);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteUser(Authentication auth) {
        userService.deleteByEmail(auth.getName());
        return ResponseEntity.ok("User deleted successfully");
    }

    @GetMapping("/profile")
    public ResponseEntity<String> getProfile(Authentication auth) {
        return ResponseEntity.ok("Hello, " + auth.getName());
    }
}