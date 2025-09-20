package com.recruitmentmanagement.service;

import com.recruitmentmanagement.dto.UserCreateRequestDto;
import com.recruitmentmanagement.entities.User;
import com.recruitmentmanagement.exception.BusinessRuleException;
import com.recruitmentmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;    // inject passwordEncoder

    public User createUser(UserCreateRequestDto request, User creator){
        // an org admin can only create users for their own organizations
        if(creator.getOrganization() == null){
            throw  new BusinessRuleException("You are not associated with any organization");
        }
        // check if username already exist in the database
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw  new BusinessRuleException("Username already exists");
        }
        User newUser = new User();
        newUser.setEmail(request.getEmail());
        // encode the password before saving in the Database
        newUser.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        newUser.setRole(request.getRole());
        newUser.setOrganization(creator.getOrganization());
        return userRepository.save(newUser);
    }
}
