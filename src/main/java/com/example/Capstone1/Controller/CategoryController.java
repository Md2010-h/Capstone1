package com.example.Capstone1.Controller;


import com.example.Capstone1.API.ApiResponse;
import com.example.Capstone1.Model.Category;
import com.example.Capstone1.Model.Product;
import com.example.Capstone1.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getCategory(){
        ArrayList<Category> categories = categoryService.getCategories();
        return ResponseEntity.status(200).body(categories);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isAdded=categoryService.addCategory(category);
        if (isAdded==false){
            return ResponseEntity.status(400).body(new ApiResponse("Category ID already exist"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Category added successfully"));

    } // end method


    @PutMapping("/update/{categoryID}")
    public ResponseEntity<?> updateCategory(@PathVariable String categoryID,@RequestBody@Valid Category category, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int isUpdated = categoryService.updateCategory(categoryID,category);


        if(isUpdated==1){
            return ResponseEntity.status(200).body(new ApiResponse("Category updated successfully"));
        }
        if(isUpdated==2){
            return ResponseEntity.status(400).body(new ApiResponse("Category ID cannot be changed"));
        }
        if(isUpdated==3){
            return ResponseEntity.status(400).body(new ApiResponse("Category ID not found"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Category not updated"));
    }


    @DeleteMapping("/delete/{categoryID}")
    public ResponseEntity<?> deleteCategory(@PathVariable String categoryID){

        boolean isDeleted = categoryService.deleteCategory(categoryID);
        if (isDeleted == true) {
            return ResponseEntity.status(200).body(new ApiResponse("Category deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
    }



    //extra end point

} // end category controller
