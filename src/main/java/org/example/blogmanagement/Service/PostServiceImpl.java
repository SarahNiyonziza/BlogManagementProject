package org.example.blogmanagement.Service;

import lombok.RequiredArgsConstructor;
import org.example.blogmanagement.Dto.PagedResponse;
import org.example.blogmanagement.Exception.ResourceNotFoundException;
import org.example.blogmanagement.Model.Post;
import org.example.blogmanagement.Model.User;
import org.example.blogmanagement.Repository.PostRepository;
import org.example.blogmanagement.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    @Autowired
    private final UserRepository UserRepository;
    private final PostRepository postRepository;

    @Override
    public Post createPost(Post post) {
        User user = UserRepository.findById(post.getUser_id()).orElseThrow(() ->new ResourceNotFoundException("user was not found"));

        return postRepository.save(post);
    }

    @Override
    public List<Post> getAllPosts() {

        return postRepository.findAll();
    }

    @Override
    public Post getPostById(String id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
    }

    @Override
    public Post updatePost(String id, Post updatedPost) {
        Post existingPost = getPostById(id);
        existingPost.setTitle(updatedPost.getTitle());
        existingPost.setContent(updatedPost.getContent());
        existingPost.setAuthor(updatedPost.getAuthor());
        existingPost.setUser_id(updatedPost.getUser_id());

        return postRepository.save(existingPost);
    }

    @Override
    public void deletePost(String id) {
        if (!postRepository.existsById(id)) {
            throw new RuntimeException("Post not found");
        }
        postRepository.deleteById(id);
    }
    @Override
    public PagedResponse<Post> getAllPostsPaged(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<Post> postPage = postRepository.findAll(pageable);

        return new PagedResponse<>(
                postPage.getContent(),
                postPage.getNumber(),
                postPage.getSize(),
                postPage.getTotalElements(),
                postPage.getTotalPages(),
                postPage.isLast()
        );
    }
}
