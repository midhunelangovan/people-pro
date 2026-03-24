package com.peoplepro.authservice.Controller;

import com.peoplepro.authservice.Constants.HeaderUtilConstants;
import com.peoplepro.authservice.DataModel.User;
import com.peoplepro.authservice.service.UserService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @GetMapping("")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> userList = userService.getAllUsers();
        return new ResponseEntity<>(userList, HttpStatus.OK);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(
            @PathVariable Long id
    ) {
        User user = userService.getById(id);
        return new ResponseEntity<>(user, HttpStatus.ACCEPTED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @GetMapping("/user-profile/{id}")
    public ResponseEntity<User> viewUserProfile(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken
            ,@PathVariable Long id
    ){
        User userDetails = userService.getMyUserProfile(id);
        return new ResponseEntity<>(userDetails, HttpStatus.OK);
    }


    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_LEAD')")
    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User userRes = userService.createUser(user);
        return new ResponseEntity<>(userRes, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody User user) {
        User userRes = userService.updateUser(id, user);
        return new ResponseEntity<>(userRes, HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_LEAD','TEAM_MEMBER')")
    @PatchMapping("/reset-password")
    public ResponseEntity<Void> updateUserPassword(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestBody Map<String, String> updatePassword
            ){
        userService.resetPassword(updatePassword);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('ADMIN,HR')")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id
    ) {
        userService.deactivateUserById(id);
        return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NO_CONTENT);
    }


}
