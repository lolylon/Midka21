package com.neckfurry.midterrm.service;

import com.neckfurry.midterrm.dto.UserDTO;
import com.neckfurry.midterrm.mapper.UserMapper;
import com.neckfurry.midterrm.repository.User;
import com.neckfurry.midterrm.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;
    
    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    @Test
    void getAllUsers_ShouldReturnAllUsers() {
        User user1 = new User();
        user1.setId(1L);
        user1.setName("John");
        user1.setEmail("john@example.com");
        user1.setBirth(LocalDate.of(1990, 1, 1));
        user1.setAge(34);
        
        User user2 = new User();
        user2.setId(2L);
        user2.setName("Jane");
        user2.setEmail("jane@example.com");
        user2.setBirth(LocalDate.of(1995, 5, 15));
        user2.setAge(29);
        
        UserDTO dto1 = new UserDTO();
        dto1.setId(1L);
        dto1.setName("John");
        dto1.setEmail("john@example.com");
        dto1.setBirth(LocalDate.of(1990, 1, 1));
        dto1.setAge(34);
        
        UserDTO dto2 = new UserDTO();
        dto2.setId(2L);
        dto2.setName("Jane");
        dto2.setEmail("jane@example.com");
        dto2.setBirth(LocalDate.of(1995, 5, 15));
        dto2.setAge(29);
        
        when(userRepository.findAll()).thenReturn(Arrays.asList(user1, user2));
        when(userMapper.toDtoList(Arrays.asList(user1, user2))).thenReturn(Arrays.asList(dto1, dto2));

        List<UserDTO> result = userService.getAllUsers();

        assertEquals(2, result.size());
        assertEquals("John", result.get(0).getName());
        assertEquals("Jane", result.get(1).getName());
        verify(userRepository, times(1)).findAll();
        verify(userMapper, times(1)).toDtoList(Arrays.asList(user1, user2));
    }

    @Test
    void getAllUsers_ShouldReturnEmptyList_WhenNoUsersExist() {
        when(userRepository.findAll()).thenReturn(Arrays.asList());
        when(userMapper.toDtoList(Arrays.asList())).thenReturn(Arrays.asList());

        List<UserDTO> result = userService.getAllUsers();

        assertTrue(result.isEmpty());
        verify(userRepository, times(1)).findAll();
        verify(userMapper, times(1)).toDtoList(Arrays.asList());
    }
}
