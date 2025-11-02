package org.example.blogmanagement.Service;

import org.example.blogmanagement.Dto.PagedResponse;
import org.example.blogmanagement.Model.Post;
import java.util.List;

public interface PostService {

    Post createPost(Post post);

    List<Post> getAllPosts();

    Post getPostById(String id);

    Post updatePost(String id, Post updatedPost);

    void deletePost(String id);

    PagedResponse<Post> getAllPostsPaged(int page, int size, String sortBy);
}
