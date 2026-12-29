package com.example.Capstone1.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {

    @NotEmpty(message = "Merchant stock ID must not be empty")
    private String merchantStockID;

    @NotEmpty(message = "product ID must not be empty")
    private String productID;

    @NotEmpty(message = "Merchant ID must not be empty")
    private String merchantID;

    @NotNull(message = "Stock must not be empty")
    @PositiveOrZero(message = "Stock must not be negative")
    private Integer stock;





}
