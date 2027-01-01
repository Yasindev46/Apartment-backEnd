package com.star_apartment.star_apartment.Service;


import com.star_apartment.star_apartment.Entity.User;
import com.star_apartment.star_apartment.Repository.UserRepository;
import com.star_apartment.star_apartment.dto.UserPasswordUpdateRequest;
import com.star_apartment.star_apartment.dto.UserProfileUpdateRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get user by ID
    public User getUserById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    // Get user by flat number
    public User getUserByFlatNumber(String flatNumber) {
        return userRepository.findByFlatNumber(flatNumber)
                .orElseThrow(() ->
                        new RuntimeException("Flat not found"));
    }

    // Save user
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Delete user
    public void deleteUser(String userName) {
        User user=userRepository.findByUserName(userName).orElseThrow(()-> new RuntimeException("User not found"));
            userRepository.delete(user);
    }

    public void updateUser(String flatNumber, UserProfileUpdateRequest request) {
        User oldUser = userRepository.findByFlatNumber(flatNumber).orElseThrow(() ->
                new RuntimeException("Flat not found"));;
        oldUser.setOwner(!request.name().isBlank()?request.name():oldUser.getOwner());
        oldUser.setPhone(!request.phone().isBlank()?request.phone():oldUser.getPhone());
        userRepository.save(oldUser);
    }

    public void updateUserPassword(String userName, UserPasswordUpdateRequest request) {
        User oldUser=userRepository.findByUserName(userName).orElseThrow(()->new RuntimeException("user not found"));
        if (request.password() != null && !request.password().isBlank()) {
            oldUser.setPassword(request.password());
            userRepository.save(oldUser);
        }else{
            throw new RuntimeException("Password is required.");
        }
    }

    public User loginUser(User request) {
        if (request == null ||
                request.getUserName() == null ||
                request.getUserName().isBlank() ||
                request.getPassword() == null ||
                request.getPassword().isBlank()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        User user = userRepository.findByUserNameIgnoreCase(request.getUserName().trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Invalid username or password"
                ));
        String storedPassword = user.getPassword();
        boolean passwordMatches = storedPassword != null && (
                storedPassword.startsWith("$2")
                        ? passwordEncoder.matches(request.getPassword(), storedPassword)
                        : storedPassword.equals(request.getPassword())
        );
        if (!passwordMatches) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        return user;
    }
}