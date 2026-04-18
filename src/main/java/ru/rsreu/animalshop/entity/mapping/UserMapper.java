package ru.rsreu.animalshop.entity.mapping;

import org.mapstruct.*;
import ru.rsreu.animalshop.entity.User;
import ru.rsreu.animalshop.entity.dto.UserRegistrationDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    User fromDTO(UserRegistrationDTO dto, String password);
}
