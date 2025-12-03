package com.neckfurry.midterrm.service;

import com.neckfurry.midterrm.dto.PostDTO;
import com.neckfurry.midterrm.mapper.PostMapper;
import com.neckfurry.midterrm.repository.Post;
import com.neckfurry.midterrm.repository.PostRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private PostMapper postMapper;

    @Mock
    private EntityManager entityManager;

    @InjectMocks
    private PostService postService;

    @Test
    void getAll_mapsEntitiesToDtos() {
        Post p = new Post();
        p.setId(1L);
        p.setTitle("t");
        p.setContent("c");

        when(postRepository.findAll()).thenReturn(List.of(p));

        PostDTO dto = new PostDTO();
        dto.setId(1L);
        dto.setTitle("t");
        dto.setContent("c");

        when(postMapper.toDtoList(anyList())).thenReturn(List.of(dto));

        List<PostDTO> result = postService.getAll();

        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());

        verify(postRepository, times(1)).findAll();
        verify(postMapper, times(1)).toDtoList(anyList());
    }
}
