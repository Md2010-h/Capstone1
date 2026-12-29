package com.example.Capstone1.Model;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Merchant {


    @NotEmpty(message = "Merchant ID must not be empty")
    private String merchantID;
    @NotEmpty(message = "Merchant name must not be empty")
    @Size(min = 4, message = "Merchant name length must be more than 3 characters")
    private String merchantName;

    // for extra end point

    private int totalProductsSold = 0;

}
