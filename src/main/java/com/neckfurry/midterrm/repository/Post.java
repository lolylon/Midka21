package com.neckfurry.midterrm.repository;


import jakarta.persistence.*;
import lombok.*;

@Entity(name = "posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    @Column(columnDefinition = "text")
    private String content;

    @ManyToOne(optional = false)

    @JoinColumn(name = "userId")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private User user;
}
