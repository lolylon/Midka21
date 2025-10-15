package com.neckfurry.midterrm.dto;

import lombok.Data;

@Data
public class PostDTO {
    private Long id;
    private String content;
    private String title;
    private Long userId;
}
