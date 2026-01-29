package com.wastepickup.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wastepickup.model.User;
import com.wastepickup.service.CurrentUserService;
import com.wastepickup.service.UserService;
import com.wastepickup.dto.ChangePasswordRequest;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final CurrentUserService currentUserService;

    public UserController(UserService userService, CurrentUserService currentUserService) {
        this.userService = userService;
        this.currentUserService = currentUserService;
    }

    // 1️⃣ Get current logged-in user profile
    @GetMapping("/profile")
    public ResponseEntity<User> getCurrentUserProfile() {
        User user = currentUserService.getCurrentUser();
        return ResponseEntity.ok(user);
    }

    // 2️⃣ Update current user's profile
    @PutMapping("/profile")
    public ResponseEntity<User> updateCurrentUserProfile(@RequestBody User userDetails) {
        User currentUser = currentUserService.getCurrentUser();
        User updatedUser = userService.updateUserProfile(currentUser.getId(), userDetails);
        return ResponseEntity.ok(updatedUser);
    }

    // 3️⃣ Change password
    @PostMapping("/change-password")
    public ResponseEntity<Map<String, String>> changePassword(@RequestBody ChangePasswordRequest request) {
        User currentUser = currentUserService.getCurrentUser();
        userService.changePassword(currentUser.getId(), request.getOldPassword(), request.getNewPassword());
        
        Map<String, String> response = new HashMap<>();
        response.put("message", "Password changed successfully");
        return ResponseEntity.ok(response);
    }

    // 4️⃣ Get user by ID (admin only)
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable Long userId) {
        User user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    // 5️⃣ Get all users (admin only)
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    // 6️⃣ Get user by email (admin only)
    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }

    // 7️⃣ Delete user (admin only)
    @DeleteMapping("/{userId}")
    public ResponseEntity<Map<String, String>> deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User deleted successfully");
        return ResponseEntity.ok(response);
    }

    // 8️⃣ Get user statistics
    @GetMapping("/stats/total")
    public ResponseEntity<Map<String, Object>> getUserStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userService.countTotalUsers());
        return ResponseEntity.ok(stats);
    }
}
