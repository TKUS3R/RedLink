package com.redlink.application.service;

import com.redlink.application.ports.in.AuthUseCase;
import com.redlink.application.ports.out.UserProfileRepositoryPort;
import com.redlink.application.ports.out.UserRepositoryPort;
import com.redlink.model.user.User;
import com.redlink.model.user.UserProfile;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService implements AuthUseCase {

    private final UserRepositoryPort userRepository;
    private final UserProfileRepositoryPort profileRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthService(UserRepositoryPort userRepository, UserProfileRepositoryPort profileRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    @Override
    public UUID register(String email, String username, String rawPassword) {
        userRepository.findByEmail(email).ifPresent(u -> { throw new IllegalArgumentException("Email already in use"); });
        userRepository.findByUsername(username).ifPresent(u -> { throw new IllegalArgumentException("Username already in use"); });

        String hash = encoder.encode(rawPassword);
        User user = User.newUser(email, username, hash);
        User saved = userRepository.save(user);

        // crear profile vacío
        UserProfile profile = UserProfile.newProfile(saved.getId());
        profileRepository.save(profile);

        return saved.getId();
    }
}
