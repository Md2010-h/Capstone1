package com.example.Capstone1.Service;


import com.example.Capstone1.API.ApiResponse;
import com.example.Capstone1.Model.Category;
import com.example.Capstone1.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService{

            private final CategoryService categoryService;


            ArrayList<Product> products = new ArrayList<>();

                    public ArrayList<Product> getProducts(){
                        return products;

                    }

            public int addProduct(Product product) {

            ArrayList<Category> categories = categoryService.getCategories();
            int isAdded;
                for (int i=0;i<products.size();i++){
                    if (products.get(i).getProductID().equalsIgnoreCase(product.getProductID())){
                        return isAdded=2;
                    }
                }



                for (int i = 0; i < categories.size(); i++) {
                    if (product.getCategoryID().equalsIgnoreCase(categories.get(i).getCategoryID())) {
                        // logic here
                        products.add(product);
                      return   isAdded = 1;
                    } // for bracket


                }
                return isAdded =3;
            } // end add


            public boolean updateProduct(String ID, Product product){

                boolean isUpdated;
                for (int i = 0; i < products.size(); i++) {
                    if (products.get(i).getProductID().equalsIgnoreCase(ID)) {
                        product.setProductID(products.get(i).getProductID());
                        products.set(i, product);
                        return isUpdated= true;
                    }
                }
                return isUpdated = false;
            }


            public boolean deleteProduct(String ID) {

                boolean isDeleted;
                for (int i = 0; i < products.size(); i++) {

                    if (products.get(i).getProductID().equalsIgnoreCase(ID)) {
                        products.remove(i);
                        return isDeleted= true;
                    }
                }

                return isDeleted= false;
            }



            // extra end point


            // last end point
            public ArrayList<Product> searchProductByName(String name){

                ArrayList<Product> productsByName = new ArrayList<>();

                for(int i=0; i<products.size(); i++){

                    if(products.get(i).getName().toLowerCase().contains(name.toLowerCase())){

                        productsByName.add(products.get(i));
                    }
                }

                return productsByName;
            }


    public ArrayList<Product> getProductByCategory(String categoryID){

        ArrayList<Category> categories = categoryService.getCategories();
        ArrayList<Product> productsByCategory = new ArrayList<>();
        boolean foundCategoryID = false;

        for(int i=0; i<categories.size(); i++){

            if(categories.get(i).getCategoryID().equalsIgnoreCase(categoryID)){
                foundCategoryID = true;
                break;
            }
        }

        if(foundCategoryID == false){
            return null;
        }


        for(int i=0; i<products.size(); i++){

            if(products.get(i).getCategoryID().equalsIgnoreCase(categoryID)){
                productsByCategory.add(products.get(i));
            }
        }

        return productsByCategory;
    }

} // end service
