package com.alok.insurance_policy_management.service;

import com.alok.insurance_policy_management.entity.User;
import com.alok.insurance_policy_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User register(User user) {
        return userRepository.save(user);
    }

  public User login(String email, String password) {

    User user = userRepository
            .findByEmail(email)
            .orElse(null);

    System.out.println("Database User = " + user);

    if(user != null &&
       user.getPassword() != null &&
       user.getPassword().equals(password)) {

        return user;
    }

    return null;
}
}