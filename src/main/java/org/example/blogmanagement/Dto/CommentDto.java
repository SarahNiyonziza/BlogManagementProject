package org.example.blogmanagement.Dto;

import lombok.Data;

@Data

public class CommentDto {
    private String id;
    private String post_id;
    private String author;
    private String content;
    private  Long user_id;

}
