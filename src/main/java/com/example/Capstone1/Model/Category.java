package com.example.Capstone1.Model;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category {

    @NotEmpty(message = "Category ID must not be empty")
    private String categoryID;
    @NotEmpty(message = "Category name must not be empty")
    @Size(min = 4, message = "category name length must be more than 3 characters")
    private String categoryName;

}
