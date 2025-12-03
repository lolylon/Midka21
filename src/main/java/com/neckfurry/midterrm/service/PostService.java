package com.neckfurry.midterrm.service;

import com.neckfurry.midterrm.dto.PostDTO;
import com.neckfurry.midterrm.mapper.PostMapper;
import com.neckfurry.midterrm.repository.Post;
import com.neckfurry.midterrm.repository.PostRepository;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final PostMapper postMapper;
    private final EntityManager entityManager;

    public PostService(PostRepository postRepository, PostMapper postMapper, EntityManager entityManager) {
        this.postRepository = postRepository;
        this.postMapper = postMapper;
        this.entityManager = entityManager;
    }

    public List<PostDTO> getAll() {
        return postMapper.toDtoList(postRepository.findAll());
    }

    public PostDTO getById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(("Post not found: " + id)));
        return postMapper.toDto(post);
    }

    public List<PostDTO> getByUserId(Long userId) {
        return postMapper.toDtoList(postRepository.findByUser_Id(userId));
    }

    public List<PostDTO> search(Optional<String> title, Optional<String> content, Optional<Long> userId) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Post> cq = cb.createQuery(Post.class);
        Root<Post> root = cq.from(Post.class);

        List<Predicate> predicates = new ArrayList<>();

        title.ifPresent(t -> predicates.add(cb.like(cb.lower(root.get("title")), "%" + t.toLowerCase() + "%")));
        content.ifPresent(c -> predicates.add(cb.like(cb.lower(root.get("content")), "%" + c.toLowerCase() + "%")));
        userId.ifPresent(u -> predicates.add(cb.equal(root.get("user").get("id"), u)));

        cq.where(predicates.toArray(new Predicate[0]));

        TypedQuery<Post> query = entityManager.createQuery(cq);
        return postMapper.toDtoList(query.getResultList());
    }
}
