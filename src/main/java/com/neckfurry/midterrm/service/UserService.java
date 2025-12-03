package com.neckfurry.midterrm.service;

import com.neckfurry.midterrm.dto.UserDTO;
import com.neckfurry.midterrm.mapper.UserMapper;
import com.neckfurry.midterrm.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<UserDTO> getAllUsers() {
        return userMapper.toDtoList(userRepository.findAll());
    }
}
