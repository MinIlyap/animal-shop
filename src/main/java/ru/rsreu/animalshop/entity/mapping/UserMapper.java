package ru.rsreu.animalshop.entity.mapping;

import org.mapstruct.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.rsreu.animalshop.entity.Role;
import ru.rsreu.animalshop.entity.User;
import ru.rsreu.animalshop.entity.dto.UserRegistrationDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    User fromDTO(UserRegistrationDTO dto, @Context PasswordEncoder encoder);

    @AfterMapping
    default void encodePassword(UserRegistrationDTO dto,
                                @MappingTarget User user,
                                @Context PasswordEncoder encoder) {
        user.setPassword(encoder.encode(dto.getPassword()));
    }
}
