package com.example.Article.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Article {

    @NotEmpty(message = "this blank should not be empty..")
    private String id;

    @NotEmpty(message = "this blank should not be empty..")
    @Size(max = 100, message = "maximum length 100 characters..")
    private String title;

    @NotEmpty(message = "This blank should not be empty..")
    @Size(min = 5, max = 20, message = "message should be more than 4 and less than 20 characters..")
    private String author;

    @NotEmpty(message = "this blank should not be empty..")
    @Size(min = 200, message = "Content should be more than 200 characters")
    private String content;

    @NotEmpty(message = "this blank should not be empty..")
    @Pattern(regexp = "^(politics|sports|technology)$", message = "Must be either politics, sports or technology")
    private String category;

    @NotEmpty(message = "this blank should not be empty..")
    @Pattern(regexp = "^https?://[^\\s?#]+\\.(png|jpe?g|gif|webp|svg|bmp|avif)(\\?[^\\s#]*)?(#[^\\s]*)?$", flags = Pattern.Flag.CASE_INSENSITIVE, message = "Must be a valid HTTP/HTTPS image URL")
    //extra
    private String imageUrl;

    private boolean isPulished;

    @JsonFormat(pattern = "dd-MM-yyyy")
    @Past(message = "Publish Date have to be past date") //extra
    private LocalDate publishDate;


}
