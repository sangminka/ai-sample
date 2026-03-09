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

    @Transactional
    public UserResponse.Min join(UserRequest.Join joinDto) {
        User user = userRepository.save(User.builder()
                .username(joinDto.getUsername())
                .password(joinDto.getPassword())
                .email(joinDto.getEmail())
                .postcode(joinDto.getPostcode())
                .address(joinDto.getAddress())
                .detailAddress(joinDto.getDetailAddress())
                .extraAddress(joinDto.getExtraAddress())
                .build());
        return new UserResponse.Min(user);
    }

}
