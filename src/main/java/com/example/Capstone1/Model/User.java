package com.example.Capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message = "User ID must not be empty")
    private String userID;
    @NotEmpty(message = "username must not be empty")
    @Size(min = 6, message = "username length must be more than 5 characters")
    private String username;

    @NotNull(message = "password must not be null")
    @Size(min = 7,message = "password length must be more than 6 characters")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*[0-9]).*$", message = "Password must contain letters and digits")
    private String password;

    @NotEmpty(message = "Email must not be empty")
    @Email
    private String email;

    @NotEmpty(message = "Role must not be empty")
    @Pattern(regexp = "^(Admin|Customer)$",message = "Role should be Admin or Customer")
    private String role;

    @NotNull(message = "Balance must not be empty")
    @Positive(message = "balance must be positive")
    private Double balance;

    // for end point change loyalty point and add to balance
    @NotNull(message = "Loyalty point must not be empty")
    @PositiveOrZero(message = "Loyalty point must be positive or 0")
    private Integer loyaltyPoint=0;



}
