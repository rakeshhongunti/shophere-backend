package com.shophere.user.service;

import com.shophere.user.dto.UserRegistrationRequest;
import com.shophere.user.dto.UserResponse;
import com.shophere.user.entity.User;
import com.shophere.user.exceptions.DuplicateEmailException;
import com.shophere.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse register(UserRegistrationRequest request) {

        //1. Normalize email
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        //2. Check duplicate registration
        if(userRepository.existsByEmail(request.email())){
            throw new DuplicateEmailException();
        }

        //.3. Validate Bcrypt byte limit
        if(request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalStateException("Password exceeds 72 UTF-8 bytes");
        }

        //4. hash the password
        String passwordHash = passwordEncoder.encode(request.password());

        //5. Create user entity
        User user = new User(
                request.firstName(),
                request.lastName(),
                request.email(),
                passwordHash
        );

        //6. Save the user
        User savedUser = userRepository.save(user);

        //7. Convert entity into response DTO.
        return new UserResponse(
                savedUser.getId(),
                savedUser.getFirstname(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getRole().name(),
                savedUser.isActive(),
                savedUser.getCreatedAt()
        );

    }
}
