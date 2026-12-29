package com.example.Capstone1.Model;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    @NotEmpty(message = "ID must not be empty")
    private String productID;
    @NotEmpty(message = "Name must not be empty")
    @Size(min = 4, message = "Name length must be more than 3 characters")
    private String name;
    @NotNull(message = "price must not be null")
    @Positive
    private Double price;
    @NotEmpty(message = "category ID must not be empty")
    private String categoryID;

}
