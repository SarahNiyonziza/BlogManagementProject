package org.example.blogmanagement.Controller;

import lombok.RequiredArgsConstructor;
import org.example.blogmanagement.Dto.CommentDto;
import org.example.blogmanagement.Dto.PagedResponse;
import org.example.blogmanagement.Model.Comment;
import org.example.blogmanagement.Service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    // Create a comment
    @PostMapping
    public ResponseEntity<Comment> createComment(@RequestBody Comment comment) {
        return ResponseEntity.ok(commentService.createComment(new CommentDto()));
    }

    // Get all comments
    @GetMapping
    public ResponseEntity<List<Comment>> getAllComments() {
        return ResponseEntity.ok(commentService.getAllComments());
    }
    @GetMapping("/paged")
    public ResponseEntity<PagedResponse<Comment>> getAllCommentsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        return ResponseEntity.ok(commentService.getAllCommentsPaged(page, size, sortBy));
    }
}
