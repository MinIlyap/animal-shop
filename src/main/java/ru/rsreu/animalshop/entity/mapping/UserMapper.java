package ru.rsreu.animalshop.entity.mapping;

import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.rsreu.animalshop.entity.Role;
import ru.rsreu.animalshop.entity.User;
import ru.rsreu.animalshop.entity.dto.UserRegistrationDTO;

@Component
@AllArgsConstructor
public class UserMapper {
    private final PasswordEncoder encoder;

    public User fromDTO(UserRegistrationDTO dto) {
        return new User(
                dto.getEmail(),
                encoder.encode(dto.getPassword()),
                dto.getUsername(),
                dto.getGender(),
                Role.USER
        );
    }
}
