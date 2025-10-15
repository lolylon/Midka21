package com.neckfurry.midterrm.mapper;

import com.neckfurry.midterrm.dto.PostDTO;
import com.neckfurry.midterrm.repository.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = ("spring"))
public interface PostMapper {
    @Mapping(target = "userId", source = "user.id")
    PostDTO toDTO(Post post);

    List<PostDTO> toDTOList(List<Post> posts);

}
