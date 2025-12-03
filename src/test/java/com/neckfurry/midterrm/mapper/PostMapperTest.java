package com.neckfurry.midterrm.mapper;

import com.neckfurry.midterrm.dto.PostDTO;
import com.neckfurry.midterrm.repository.Post;
import com.neckfurry.midterrm.repository.User;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class PostMapperTest {

    private final PostMapper postMapper = new PostMapper();

    @Test
    void toDto_ShouldConvertPostToPostDTO() {
        User user = new User();
        user.setId(1L);
        user.setName("John");
        
        Post post = new Post();
        post.setId(1L);
        post.setTitle("Test Title");
        post.setContent("Test Content");
        post.setUser(user);

        PostDTO result = postMapper.toDto(post);

        assertNotNull(result);
        assertEquals(post.getId(), result.getId());
        assertEquals(post.getTitle(), result.getTitle());
        assertEquals(post.getContent(), result.getContent());
        assertEquals(post.getUser().getId(), result.getUserId());
    }

    @Test
    void toDto_ShouldReturnNull_WhenPostIsNull() {
        PostDTO result = postMapper.toDto(null);

        assertNull(result);
    }
}
