package com.CN.Gym.controller;

import com.CN.Gym.dto.GymDto;
import com.CN.Gym.model.Gym;
import com.CN.Gym.service.GymService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class GymController {

    @Autowired
    private GymService gymService;

    // 1. GET “/gym/all”: ADMIN
    @GetMapping("/gym/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Gym>> getAllGyms() {
        return ResponseEntity.ok(gymService.getAllGyms());
    }

    // 2. GET “/gym/{id}”: ADMIN
    @GetMapping("/gym/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Gym> getGymById(@PathVariable Long id){
        return ResponseEntity.ok(gymService.getGymById(id));
    }

    // 3. POST /gym/create: ADMIN
    @PostMapping("/gym/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> createGym(@RequestBody GymDto gymDto) {
        gymService.createGym(gymDto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    // 4. PUT "/gym/{id}": ADMIN
    @PutMapping("/gym/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> updateGym(@RequestBody GymDto gymDto, @PathVariable Long id){
        gymService.updateGym(gymDto, id);
        return ResponseEntity.ok().build();
    }

    // 5. DELETE "/gym/{id}": ADMIN
    @DeleteMapping("/gym/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteGym(@PathVariable Long id){
        gymService.deleteGymById(id);
        return ResponseEntity.ok().build();
    }

    // 6. POST "/gym/addMember": ADMIN
    @PostMapping("/gym/addMember")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> addMember(@RequestParam Long userId, @RequestParam Long gymId) {
        gymService.addMember(userId, gymId);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    // 7. DELETE "/gym/deleteMember": ADMIN
    @DeleteMapping("/gym/deleteMember")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteMember(@RequestParam("userId") Long userId, @RequestParam("gymId") Long gymId) {
        gymService.deleteMember(userId, gymId);
        return ResponseEntity.ok().build();
    }
}
