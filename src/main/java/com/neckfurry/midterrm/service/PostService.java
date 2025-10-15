package com.neckfurry.midterrm.service;

import com.neckfurry.midterrm.dto.PostDTO;
import com.neckfurry.midterrm.mapper.PostMapper;
import com.neckfurry.midterrm.repository.Post;
import com.neckfurry.midterrm.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final PostMapper postMapper;

    public List<PostDTO> getAll() {
        return postMapper.toDTOList(postRepository.findAll());
    }

    public PostDTO getById(Long id) {
        Post post = postRepository.findById(id).orElseThrow(() -> new IllegalArgumentException(("Post not found: " + id)));
        return postMapper.toDTO(post);
    }

    public List<PostDTO> getByUserId(Long userId) {
        return postMapper.toDTOList(postRepository.findByUser_Id(userId));
    }

}
