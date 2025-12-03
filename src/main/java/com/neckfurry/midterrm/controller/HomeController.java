package com.neckfurry.midterrm.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "localhost:8083/api/posts" +
                "localhost:8083/api/users" +
                "localhost:8083/api/posts/{id}" +
                "localhost:8083/api/posts/by-user/{userId}";
    }
}
