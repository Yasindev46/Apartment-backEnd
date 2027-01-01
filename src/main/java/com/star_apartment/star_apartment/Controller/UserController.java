package com.star_apartment.star_apartment.Controller;

import com.star_apartment.star_apartment.Entity.User;
import com.star_apartment.star_apartment.Service.UserService;
import com.star_apartment.star_apartment.dto.FlatDataResponse;
import com.star_apartment.star_apartment.dto.UserPasswordUpdateRequest;
import com.star_apartment.star_apartment.dto.UserProfileUpdateRequest;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Get all users
    @GetMapping
    public ResponseEntity <List<FlatDataResponse>> getAllUsers() {
        List<FlatDataResponse> userList= userService.getAllUsers().stream()
                .map(this::toFlatDataResponse)
                .toList();
            return new ResponseEntity<>(userList, HttpStatus.OK);
    }

    // Get user by ID
    @GetMapping("/{id}")
    public FlatDataResponse getUserById(@PathVariable String id) {
        return toFlatDataResponse(userService.getUserById(id));
    }

    // Get user by flat number
    @GetMapping("/flat/{flatNumber}")
    public ResponseEntity<FlatDataResponse> getUserByFlatNumber(@PathVariable String flatNumber) {
        try {
            FlatDataResponse user = toFlatDataResponse(userService.getUserByFlatNumber(flatNumber));
            if(user!=null){
                return new ResponseEntity<>(user,HttpStatus.OK);
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Save user
    @PostMapping
    public FlatDataResponse saveUser(@RequestBody User user) {
        return toFlatDataResponse(userService.saveUser(user));
    }

    @PostMapping("/login")
    public ResponseEntity<FlatDataResponse> loginUser(@RequestBody User user) {
        try{
        FlatDataResponse loginUser=toFlatDataResponse(userService.loginUser(user));
        if(loginUser!=null){
            return new ResponseEntity<>(loginUser,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }} catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    // Update user
    @PutMapping("/updateProfile/{flatNumber}")
    public ResponseEntity<String> updateUser(
            @Valid @RequestBody UserProfileUpdateRequest request,
            @PathVariable String flatNumber) {
        try {
           userService.updateUser(flatNumber, request);
          return new ResponseEntity<>("Updated successfully",HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Updating failed",HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/updatePassword/{userName}")
    public ResponseEntity<String> updateUserPassword(
           @Valid @RequestBody UserPasswordUpdateRequest request,
            @PathVariable String userName) {
        try {
            userService.updateUserPassword(userName, request);
            return new ResponseEntity<>("Password updated successfully",HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Password updating failed",HttpStatus.BAD_REQUEST);
        }
    }

    // Delete user
    @DeleteMapping("/delete/{userName}")
    public String deleteUser(@PathVariable String userName) {
        userService.deleteUser(userName);
        return "User deleted successfully";
    }

    private FlatDataResponse toFlatDataResponse(User user) {
        return new FlatDataResponse(
                user.getFlatNumber(),
                user.getOwner(),
                user.getPhone(),
                user.getUserName()
        );
    }

}