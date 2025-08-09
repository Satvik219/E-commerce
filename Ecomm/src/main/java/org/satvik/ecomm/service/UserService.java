package org.satvik.ecomm.service;

import org.satvik.ecomm.entities.User;
import org.satvik.ecomm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        User user = userRepository.findByEmail(email);
        if(user!=null && user.getPassword().equals(password)){
            return user;
        }
        return null;//invalid credentials

    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
