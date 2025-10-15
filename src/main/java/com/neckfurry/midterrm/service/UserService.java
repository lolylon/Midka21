package com.neckfurry.midterrm.service;

import com.neckfurry.midterrm.dto.UserDTO;
import com.neckfurry.midterrm.mapper.UserMapper;
import com.neckfurry.midterrm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserDTO>getAllUsers() {
        return userMapper.toDTOList(userRepository.findAll());
    }
}
