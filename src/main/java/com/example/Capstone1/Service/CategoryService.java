package com.example.Capstone1.Service;


import com.example.Capstone1.Model.Category;
import com.example.Capstone1.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {

    ArrayList<Category> categories = new ArrayList<>();


    public ArrayList<Category> getCategories(){
        return categories;
    }

    public boolean addCategory(Category category) {
        boolean isAdded;
        for (int i=0;i<categories.size();i++){
            if (categories.get(i).getCategoryID().equalsIgnoreCase(category.getCategoryID())){

                return isAdded=false;
            }
        }

        categories.add(category);
        return isAdded=true;
    }

    public int updateCategory(String ID, Category category) {

        int isUpdated;
        for (int i = 0; i < categories.size(); i++) {

            if (categories.get(i).getCategoryID().equalsIgnoreCase(ID)) {
                if (categories.get(i).getCategoryID().equals(category.getCategoryID())==false){
                    return isUpdated=2;
                }
                categories.set(i, category);
                return isUpdated= 1;
            }
        }
        return isUpdated = 3;
    }

    public boolean deleteCategory(String ID) {

        boolean isDeleted;
        for (int i = 0; i < categories.size(); i++) {

            if (categories.get(i).getCategoryID().equalsIgnoreCase(ID)) {
                categories.remove(i);
                return isDeleted= true;
            }
        }

        return isDeleted= false;
    }



    // extra end point




}
