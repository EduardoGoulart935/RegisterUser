package com.Ed.RegisterUser.controller;

import com.Ed.RegisterUser.business.UserService;
import com.Ed.RegisterUser.infrastructure.entitys.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody User user){
        userService.saveUser(user);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<User> searchUserEmail(@RequestParam String email){
        return ResponseEntity.ok(userService.searchUserEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteUserEmail(@RequestParam String email){
        userService.deleteUserEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> updateUserId(@RequestParam Integer id,
                                                      @RequestBody User user){
        userService.updateUserId(id, user);
        return ResponseEntity.ok().build();
    }
}
