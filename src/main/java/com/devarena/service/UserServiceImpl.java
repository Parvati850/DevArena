package com.devarena.service;

import com.devarena.dto.UserRegistrationDTO;
import com.devarena.entity.Level;
import com.devarena.entity.PlayerProgress;
import com.devarena.entity.User;
import com.devarena.enums.Role;
import com.devarena.repository.LevelRepository;
import com.devarena.repository.PlayerProgressRepository;
import com.devarena.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PlayerProgressRepository progressRepository;
    private final LevelRepository levelRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public User registerUser(UserRegistrationDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(Role.PLAYER)
                .build();
        
        user = userRepository.save(user);

        // Initialize Player Progress with Level 1 if exists, or null
        Level firstLevel = levelRepository.findByOrderIndex(1).orElse(null);

        PlayerProgress progress = PlayerProgress.builder()
                .user(user)
                .currentLevel(firstLevel)
                .totalXp(0)
                .build();
        progressRepository.save(progress);

        return user;
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
