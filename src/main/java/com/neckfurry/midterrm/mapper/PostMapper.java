package com.neckfurry.midterrm.mapper;

import com.neckfurry.midterrm.dto.PostDTO;
import com.neckfurry.midterrm.repository.Post;
import com.neckfurry.midterrm.repository.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PostMapper {

    public PostDTO toDto(Post post) {
        if (post == null)
            return null;
        PostDTO dto = new PostDTO();
        dto.setId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        User user = post.getUser();
        dto.setUserId(user == null ? null : user.getId());
        return dto;
    }

    public List<PostDTO> toDtoList(List<Post> posts) {
        if (posts == null)
            return null;
        return posts.stream().map(this::toDto).collect(Collectors.toList());
    }


}
