package com.neckfurry.midterrm.dto;

public class PostDTO {
    private Long id;
    private String content;
    private String title;
    private Long userId;

    public PostDTO() {}

    public PostDTO(Long id, String content, String title, Long userId) {
        this.id = id;
        this.content = content;
        this.title = title;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
