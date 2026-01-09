package com.pro.mockito.service;

import com.pro.mockito.model.User;
import com.pro.mockito.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final EmailService emailService;

    public User createUser(User user){
        if(userRepository.existsByEmail(user.getEmail())){
            throw new IllegalArgumentException("Email already exist");
        }

        User savedUser = userRepository.save(user);
        emailService.sendWelcomeEmail(user.getEmail());

        return savedUser;
    }

    public User getUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void deleteUser(Long id){
        User user = getUserById(id);
        userRepository.delete(user);
        emailService.sendWelcomeEmail(user.getEmail());
    }

}
