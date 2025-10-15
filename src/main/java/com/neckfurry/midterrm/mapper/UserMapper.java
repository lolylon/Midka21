package com.neckfurry.midterrm.mapper;

import com.neckfurry.midterrm.dto.UserDTO;
import com.neckfurry.midterrm.repository.User;
import org.mapstruct.Mapper;


import java.util.List;


@Mapper(componentModel = ("spring"))
public interface UserMapper {
    UserDTO toDTO(User user);

    User toEntity(UserDTO userDTO);

    List<UserDTO> toDTOList(List<User> users);
}
