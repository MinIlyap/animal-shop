package ru.rsreu.animalshop.service;

import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.rsreu.animalshop.entity.User;
import ru.rsreu.animalshop.entity.dto.UserRegistrationDTO;
import ru.rsreu.animalshop.entity.mapping.UserMapper;
import ru.rsreu.animalshop.repository.UserRepository;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepo;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public void register(UserRegistrationDTO dto) {
        if (userRepo.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Пользователь с таким email уже существует");
        }

        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Пароли не совпадают");
        }

        userRepo.save(userMapper.fromDTO(dto, passwordEncoder.encode(dto.getPassword())));
    }

    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
    }
}
