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
        User user = new User();

        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setUsername(dto.getUsername());
        user.setGender(dto.getGender());
        System.out.println(dto.getGender());
        user.setRole(Role.USER);

        return user;
    }
}
