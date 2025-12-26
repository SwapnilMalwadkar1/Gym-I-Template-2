package com.CN.Gym.controller;

import com.CN.Gym.dto.UserRequest;
import com.CN.Gym.dto.WorkoutDto;
import com.CN.Gym.model.User;
import com.CN.Gym.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    // 1. GET “/user/all”: ADMIN
    @GetMapping("/user/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // 2. POST "/user/register": PUBLIC
    @PostMapping("/user/register")
    public ResponseEntity<Void> registerUser(@RequestBody UserRequest userRequest) {
        userService.createUser(userRequest);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    // 3. GET “/user/{id}”: CUSTOMER
    @GetMapping("/user/{id}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // 4. PUT "/user/{id}": CUSTOMER
    @PutMapping("/user/{id}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Void> updateUser(@RequestBody UserRequest userRequest, @PathVariable Long id){
        userService.updateUser(userRequest, id);
        return ResponseEntity.ok().build();
    }

    // 5. DELETE "/user/{id}": ADMIN
    @DeleteMapping("/user/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }

    // 6. POST "/user/workout/{userId}": TRAINER
    @PostMapping("/user/workout/{userId}")
@PreAuthorize("hasRole('TRAINER')")
public ResponseEntity<User> addWorkout(@RequestBody WorkoutDto workoutDto,
                                       @PathVariable Long userId) {
    User updatedUser = userService.addWorkout(workoutDto, userId);
    return new ResponseEntity<>(updatedUser, HttpStatus.CREATED);
}

}
