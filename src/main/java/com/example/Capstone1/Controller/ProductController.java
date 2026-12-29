package com.example.Capstone1.Controller;


import com.example.Capstone1.API.ApiResponse;
import com.example.Capstone1.Model.Category;
import com.example.Capstone1.Model.Product;
import com.example.Capstone1.Service.CategoryService;
import com.example.Capstone1.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController{


                private final ProductService productService;

                @GetMapping("/get")
                public ResponseEntity<?> getProduct(){
                    ArrayList<Product> products = productService.getProducts();

                    return ResponseEntity.status(200).body(products);
                }

                @PostMapping("/add")
                public ResponseEntity<?> addProduct(@RequestBody@Valid Product product, Errors errors){
                    if(errors.hasErrors()) {
                        String message = errors.getFieldError().getDefaultMessage();
                        return ResponseEntity.status(400).body(message);
                    }
                    int isAdded = productService.addProduct(product);
                    if (isAdded==1) {
                        return ResponseEntity.status(200).body(new ApiResponse("Product added successfully"));
                    }
                    if (isAdded==2) {
                        return ResponseEntity.status(400).body(new ApiResponse("Product ID already exist"));
                    }


                    return ResponseEntity.status(400).body(new ApiResponse("Category ID not found"));
                } // end method


                @PutMapping("/update/{productID}")
                public ResponseEntity<?> updateProduct(@PathVariable String productID,@RequestBody@Valid Product product, Errors errors){
                    if(errors.hasErrors()){
                        String message = errors.getFieldError().getDefaultMessage();
                        return ResponseEntity.status(400).body(message);
                    }

                    boolean isUpdated = productService.updateProduct(productID,product);
                    if(isUpdated == true){
                        return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully"));
                    }

                    return ResponseEntity.status(400).body(new ApiResponse("Product ID not found"));

                }

                @DeleteMapping("/delete/{productID}")
                public ResponseEntity<?> deleteProduct(@PathVariable String productID){

                    boolean isDeleted = productService.deleteProduct(productID);
                    if (isDeleted==true){
                        return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully"));
                    }

                    return ResponseEntity.status(400).body(new ApiResponse("Product ID not found"));
                }



                // extra end point


                // last extra end point
                @GetMapping("/search-product-by-name/{name}")
                public ResponseEntity<?> searchProductByName(@PathVariable String name){

                    ArrayList<Product> productsByName = productService.searchProductByName(name);

                    return ResponseEntity.status(200).body(productsByName);
                }


                @GetMapping("/get-product-by-category/{categoryID}")
                public ResponseEntity<?> getProductByCategory(@PathVariable String categoryID){

                    ArrayList<Product> productsByCategory = productService.getProductByCategory(categoryID);

                    if(productsByCategory == null){
                        return ResponseEntity.status(400).body(new ApiResponse("Category ID not found"));
                    }

                    return ResponseEntity.status(200).body(productsByCategory);
                }


} // end controller
