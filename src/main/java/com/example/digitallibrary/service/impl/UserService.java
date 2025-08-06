package com.example.digitallibrary.service.impl;

import com.example.digitallibrary.dto.request.UserCreationRequest;
import com.example.digitallibrary.dto.response.UserCreationResponse;
import com.example.digitallibrary.enums.Operator;
import com.example.digitallibrary.enums.UserFilter;
import com.example.digitallibrary.model.User;
import com.example.digitallibrary.enums.UserType;
import com.example.digitallibrary.repository.UserCacheRepository;
import com.example.digitallibrary.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${student.authority}")
    private String studentAuthority;

    @Value("${admin.authority}")
    private String adminAuthority;

    @Autowired
    private UserCacheRepository userCacheRepository;

    public UserCreationResponse addStudent(UserCreationRequest request) {
        User user = request.toUser();
        user.setUserType(UserType.STUDENT);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAuthorities(studentAuthority);

        User userFromDb = userRepository.save(user);

         return UserCreationResponse.builder().
                 userAddress(userFromDb.getAddress()).
                 userEmail(userFromDb.getEmail()).
                 userPhone(userFromDb.getPhoneNo()).
                 userName(userFromDb.getName()).
                 build();
    }

    public List<User> filter(UserFilter filterBy, Operator operator, String value) {
        switch (filterBy) {
            case NAME:
                switch (operator) {
                    case EQUALS:
                        return userRepository.findByName(value);
                    case LIKE:
                        return userRepository.findByNameContains(value);
                }
        }

        return new ArrayList<>();
    }

    public User checkIfUserIsValid(String userEmail) {

        return userRepository.findByEmail(userEmail);
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = userCacheRepository.getUser(email);

        if (user != null) {
            return user;
        }

        user = userRepository.findByEmail(email);

        if (user == null) {
            throw new UsernameNotFoundException("No user found");
        }

        userCacheRepository.setUser(email, user);
        return user;
    }

    public UserCreationResponse addAdmin(UserCreationRequest request) {

        User user = request.toUser();
        user.setUserType(UserType.ADMIN);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAuthorities(adminAuthority);

        User userFromDb = userRepository.save(user);

        return UserCreationResponse.builder().
                userAddress(userFromDb.getAddress()).
                userEmail(userFromDb.getEmail()).
                userPhone(userFromDb.getPhoneNo()).
                userName(userFromDb.getName()).
                build();

    }
}


