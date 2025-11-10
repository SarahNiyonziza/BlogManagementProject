package org.example.blogmanagement.Service;

import org.example.blogmanagement.Dto.CommentDto;
import org.example.blogmanagement.Dto.PagedResponse;
import org.example.blogmanagement.Model.Comment;
import org.example.blogmanagement.Repository.CommentRepository;
import org.example.blogmanagement.Repository.PostRepository;
import org.example.blogmanagement.Repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public CommentService(CommentRepository commentRepository,
                          UserRepository userRepository,
                          PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    //  Create comment only if user and post exist
    public Comment createComment(CommentDto dto) {
        if (!userRepository.existsById(dto.getUser_id())) {
            throw new RuntimeException("User not found with ID: " + dto.getUser_id());
        }

        if (!postRepository.existsById(dto.getPost_id())) {
            throw new RuntimeException("Post not found with ID: " + dto.getPost_id());
        }

        Comment comment = new Comment();
        comment.setAuthor(dto.getAuthor());
        comment.setUser_id(dto.getUser_id());
        comment.setPost_id(dto.getPost_id());
        comment.setContent(dto.getContent());

        return commentRepository.save(comment);
    }

    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    public PagedResponse<Comment> getAllCommentsPaged(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<Comment> commentPage = commentRepository.findAll(pageable);

        return new PagedResponse<>(
                commentPage.getContent(),
                commentPage.getNumber(),
                commentPage.getSize(),
                commentPage.getTotalElements(),
                commentPage.getTotalPages(),
                commentPage.isLast()
        );
    }
}