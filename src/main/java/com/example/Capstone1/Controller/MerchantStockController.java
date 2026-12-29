package com.example.Capstone1.Controller;

import com.example.Capstone1.API.ApiResponse;
import com.example.Capstone1.Model.Merchant;
import com.example.Capstone1.Model.MerchantStock;
import com.example.Capstone1.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;


    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStock(){
        ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantStocks();
        return ResponseEntity.status(200).body(merchantStocks);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int isAddedMerchantStock = merchantStockService.addMerchantStock(merchantStock);
        if (isAddedMerchantStock==0) {
            return ResponseEntity.status(400).body(new ApiResponse("Stock value should be more than 10"));
        }
        if (isAddedMerchantStock==1) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock added successfully"));
        }
        if (isAddedMerchantStock==2) {
            return ResponseEntity.status(400).body(new ApiResponse("Product ID not found"));
        }
        if (isAddedMerchantStock==3) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant ID not found"));
        }
        if (isAddedMerchantStock==4) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock ID already exist"));
        }
        if (isAddedMerchantStock==5) {
            return ResponseEntity.status(400).body(new ApiResponse("Product already registered with this merchant"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not added"));
    } // end method

    @PutMapping("/update/{merchantStockID}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String merchantStockID,@RequestBody@Valid MerchantStock merchantStock,Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = merchantStockService.updateMerchantStock(merchantStockID,merchantStock);
        if(isUpdated==true){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant stock updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
    }



    @DeleteMapping("/delete/{merchantStockID}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String merchantStockID){

        boolean isDeleted = merchantStockService.deleteMerchantStock(merchantStockID);
        if (isDeleted == true) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant stock deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
    }



    // extra end point

    @PutMapping("/increase-stock/{productID}/{merchantID}/{amount}")
    public ResponseEntity<?> increaseStock(@PathVariable String productID,@PathVariable String merchantID,@PathVariable int amount){


        int isIncreaseStock = merchantStockService.addStockProduct(productID,merchantID,amount);
        if (isIncreaseStock == 0){

            return ResponseEntity.status(400).body(new ApiResponse("The amount should be 1 or more"));
        }
        if (isIncreaseStock == 1){

            return ResponseEntity.status(200).body(new ApiResponse("Stock increased successfully"));
        }
        if (isIncreaseStock == 2){

            return ResponseEntity.status(400).body(new ApiResponse("Product ID not found"));
        }
        if (isIncreaseStock == 3){

            return ResponseEntity.status(400).body(new ApiResponse("Merchant ID not found"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));

    }



    @GetMapping("/get-low-stock/{merchantID}")
    public ResponseEntity<?> getLowStock(@PathVariable String merchantID){

        ArrayList<MerchantStock> lowStock = merchantStockService.getLowStock(merchantID);

        if (lowStock == null){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
        }
        return ResponseEntity.status(200).body(lowStock);
    }


} // end controller
