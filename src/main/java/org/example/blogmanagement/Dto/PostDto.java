package org.example.blogmanagement.Dto;

import lombok.Data;

@Data
public class PostDto {
    private String id;
    private String title;
    private String content;
    private String author;
    private Long User_id;
}
