package com.example.Management_System.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.AssertFalse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Title cannot be empty")
    @Size(max= 100,message = "Title cannot be more then 100 character")
    private String title;

    @NotEmpty(message = "Author cannot be empty")
    @Size(min = 4,max = 20,message = "Author must be at least 4 character and less then 20 character")
    private String author;

    @NotEmpty(message = "Content cannot be empty")
    @Size(min = 200,message = "Content must be at least 200 character")
    private String content;

    @NotEmpty(message = "Category cannot be empty")
    @Pattern(regexp = "^(politics|sport|technology)$",message = "Category must be either politics, sport, or technology")
    private String category;

    @NotEmpty(message = "Image URL cannot be empty")
    private String imageURL;

    @AssertFalse
    private boolean isPublished;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;
}
