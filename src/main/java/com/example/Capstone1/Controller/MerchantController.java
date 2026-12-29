package com.example.Capstone1.Controller;


import com.example.Capstone1.API.ApiResponse;
import com.example.Capstone1.Model.Category;
import com.example.Capstone1.Model.Merchant;
import com.example.Capstone1.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController{

    private final MerchantService merchantService;


    @GetMapping("/get")
    public ResponseEntity<?> getMerchant(){
        ArrayList<Merchant> merchants = merchantService.getMerchants();
        return ResponseEntity.status(200).body(merchants);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isAdded = merchantService.addMerchant(merchant);
        if (isAdded==true){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant ID already exist"));
    } // end method


    @PutMapping("/update/{merchantID}")
    public ResponseEntity<?> updateMerchant(@PathVariable String merchantID,@RequestBody@Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = merchantService.updateMerchant(merchantID,merchant);

        if(isUpdated==true){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
    }


    @DeleteMapping("/delete/{merchantID}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String merchantID){

        boolean isDeleted = merchantService.deleteMerchant(merchantID);
        if (isDeleted == true) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
    }

    // extra end point



        // extra end point 2
        @GetMapping("/get-total-products-sold/{merchantID}")
        public ResponseEntity<?> getTotalProductsSold(@PathVariable String merchantID) {

            int totalProductsSold = merchantService.getTotalProductsSold(merchantID);

            if (totalProductsSold == -1) {
                return ResponseEntity.status(400).body(new ApiResponse("Merchant ID not found"));
            }

            return ResponseEntity.status(200).body(new ApiResponse("Total products sold: " + totalProductsSold));
        }



}
