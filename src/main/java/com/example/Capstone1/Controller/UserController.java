package com.example.Capstone1.Controller;


import com.example.Capstone1.API.ApiResponse;
import com.example.Capstone1.Model.MerchantStock;
import com.example.Capstone1.Model.Product;
import com.example.Capstone1.Model.User;
import com.example.Capstone1.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;


    @GetMapping("/get")
    public ResponseEntity<?> getUser(){
        ArrayList<User> users = userService.getUsers();
        return ResponseEntity.status(200).body(users);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isAdded = userService.addUser(user);
        if (isAdded==true){
            return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User ID already exist"));
    } // end method

    @PutMapping("/update/{userID}")
    public ResponseEntity<?> updateUser(@PathVariable String userID,@RequestBody@Valid User user,Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = userService.updateUser(userID,user);
        if(isUpdated==true){
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }



    @DeleteMapping("/delete/{userID}")
    public ResponseEntity<?> deleteUser(@PathVariable String userID){

        boolean isDeleted = userService.deleteUser(userID);
        if (isDeleted == true) {
            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }


    // extra end point


    @PutMapping("/buy-product/{userID}/{productID}/{merchantID}")
    public ResponseEntity<?> buyProduct(@PathVariable String userID,@PathVariable String productID, @PathVariable String merchantID){
        int isBuying = userService.buyProduct(userID,productID,merchantID);
        if (isBuying == 1) {
            return ResponseEntity.status(200).body(new ApiResponse("Product Purchased successfully"));
        }
        if (isBuying == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("User ID not found"));
        }
        if (isBuying == 3) {
            return ResponseEntity.status(400).body(new ApiResponse("Product ID not found"));
        }
        if (isBuying == 4) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant ID not found"));
        }
        if (isBuying == 5) {
            return ResponseEntity.status(400).body(new ApiResponse("Product is out of stock"));
        }
        if (isBuying == 6) {
            return ResponseEntity.status(400).body(new ApiResponse("User balance not enough"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Purchased failed"));
    }



        // from 5 extra end point

    @GetMapping("/get-cheaper-alternatives/{userID}/{productID}")
    public ResponseEntity<?> getCheaperAlternatives(@PathVariable String userID, @PathVariable String productID) {

        ArrayList<Product> cheaperProducts = userService.getCheaperAlternatives(userID, productID);

        if (cheaperProducts == null) {
            return ResponseEntity.status(400).body(new ApiResponse("User ID or Product ID not found"));
        }

        return ResponseEntity.status(200).body(cheaperProducts);
    }






    // end point by budget


    @GetMapping("/get-product-by-balance/{userID}")
    public ResponseEntity<?> getByBalance(@PathVariable String userID){
        ArrayList<Product> productsByBalance = userService.getByBalance(userID);

        if (productsByBalance==null){
            return ResponseEntity.status(400).body(new ApiResponse("User ID not found"));
        }

        return ResponseEntity.status(200).body(productsByBalance);
    }



        // first extra end point
    @PutMapping("/change-loyalty-point/{userID}")
    public ResponseEntity<?> changeLoyaltyPoint(@PathVariable String userID){

        int changeStatus = userService.changeLoyaltyPoint(userID);

        if (changeStatus ==1){
            return ResponseEntity.status(200).body(new ApiResponse("Loyalty points redeemed successfully, 250 Riyals added to your balance"));
        }
        if (changeStatus ==2){
            return ResponseEntity.status(200).body(new ApiResponse("Loyalty points redeemed successfully, 100 Riyals added to your balance"));
        }
        if (changeStatus ==3){
            return ResponseEntity.status(400).body(new ApiResponse("Loyalty points are less than 100, no balance added"));
        }

            return ResponseEntity.status(400).body(new ApiResponse("User not found"));




    }

    @PutMapping("/recharge-balance/{userID}/{amount}")
    public ResponseEntity<?> rechargeBalance(@PathVariable String userID, @PathVariable double amount){

        int isRecharged = userService.rechargeBalance(userID, amount);

        if(isRecharged == 1){
            return ResponseEntity.status(200).body(new ApiResponse("Balance recharged successfully"));
        }

        if(isRecharged == 2){
            return ResponseEntity.status(400).body(new ApiResponse("Recharge amount must be greater than zero"));
        }

        if(isRecharged == 3){
            return ResponseEntity.status(400).body(new ApiResponse("User ID not found"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Balance not recharged"));
    }



}
