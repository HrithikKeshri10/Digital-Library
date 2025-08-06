package com.example.digitallibrary.controller;

import com.example.digitallibrary.dto.request.UserCreationRequest;
import com.example.digitallibrary.dto.response.UserCreationResponse;
import com.example.digitallibrary.enums.Operator;
import com.example.digitallibrary.enums.UserFilter;
import com.example.digitallibrary.model.User;
import com.example.digitallibrary.service.impl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")

public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/addStudent")
    public UserCreationResponse addStudent(@RequestBody @Validated UserCreationRequest request) {
        return userService.addStudent(request);
    }

    @PostMapping("/addAdmin")
    public UserCreationResponse addAdmin(@RequestBody @Validated UserCreationRequest request) {
        return userService.addAdmin(request);
    }


    @GetMapping("/filter")
    public List<User> filteredUser(@RequestParam("filterBy") UserFilter filterBy,
                                      @RequestParam("operator") Operator operator,
                                      @RequestParam("value") String value) {
        return userService.filter(filterBy, operator, value);
    }
}
