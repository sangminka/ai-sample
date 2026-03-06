package com.example.demo.user;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;

    public boolean usernameCheck(String username) {
        Optional<User> userOP = userRepository.findByUsername(username);
        return userOP.isPresent();
    }

}
