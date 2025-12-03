package com.neckfurry.midterrm.mapper;

import com.neckfurry.midterrm.dto.UserDTO;
import com.neckfurry.midterrm.repository.User;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    private final UserMapper userMapper = Mappers.getMapper(UserMapper.class);

    @Test
    void toDto_ShouldConvertUserToUserDTO() {
        User user = new User();
        user.setId(1L);
        user.setName("John");
        user.setEmail("john@example.com");
        user.setBirth(LocalDate.of(1990, 1, 1));
        user.setAge(34);

        UserDTO result = userMapper.toDto(user);

        assertNotNull(result);
        assertEquals(user.getId(), result.getId());
        assertEquals(user.getName(), result.getName());
        assertEquals(user.getEmail(), result.getEmail());
        assertEquals(user.getBirth(), result.getBirth());
        assertEquals(user.getAge(), result.getAge());
    }

    @Test
    void toDto_ShouldReturnNull_WhenUserIsNull() {
        UserDTO result = userMapper.toDto(null);

        assertNull(result);
    }
}
