package com.neckfurry.midterrm.controller;

import com.neckfurry.midterrm.dto.PostDTO;
import com.neckfurry.midterrm.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public List<PostDTO> getAll() {
        return postService.getAll();
    }

    @GetMapping("/{id}")
    public PostDTO getById(@PathVariable Long id) {
        return postService.getById(id);
    }

    @GetMapping("/by-user/{userId}")
    public List<PostDTO> getByUser(@PathVariable Long userId) {
        return postService.getByUserId(userId);
    }
}


