package org.example.blogmanagement.Model;


import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "post")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    @Id
    private String Post_id;
    @Column(name = "users")
    private Long User_id;
    private String title;
    private String content;
    private String author;
}
