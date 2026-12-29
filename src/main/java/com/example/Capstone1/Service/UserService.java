package com.example.Capstone1.Service;

import com.example.Capstone1.Model.Merchant;
import com.example.Capstone1.Model.MerchantStock;
import com.example.Capstone1.Model.Product;
import com.example.Capstone1.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {

            private final ProductService productService;
            private final MerchantService merchantService;
            private final MerchantStockService merchantStockService;
            ArrayList<User> users = new ArrayList<>();


            public ArrayList<User> getUsers(){
                return users;
            }

            public boolean addUser(User user) {

                boolean isAdded;
                for (int i=0;i<users.size();i++){
                    if (users.get(i).getUserID().equalsIgnoreCase(user.getUserID())){
                        return isAdded=false;
                    }
                }
                user.setLoyaltyPoint(0);
                users.add(user);
                return isAdded=true;
            }

            public boolean updateUser(String ID, User user) {

                boolean isUpdated;
                for (int i = 0; i < users.size(); i++) {

                    if (users.get(i).getUserID().equalsIgnoreCase(ID)) {
                        user.setLoyaltyPoint(users.get(i).getLoyaltyPoint());
                        user.setUserID(users.get(i).getUserID());
                        users.set(i, user);
                        return isUpdated= true;
                    }
                }
                return isUpdated = false;
            }

            public boolean deleteUser(String ID) {

                boolean isDeleted;
                for (int i = 0; i < users.size(); i++) {

                    if (users.get(i).getUserID().equalsIgnoreCase(ID)) {
                        users.remove(i);
                        return isDeleted= true;
                    }
                }

                return isDeleted= false;
            }


            // extra end point




            // 12 user buy product

            public int buyProduct(String userID, String productID, String merchantID) {
                ArrayList<Product> products = productService.getProducts();
                ArrayList<Merchant> merchants = merchantService.getMerchants();

                int isBuying;

                boolean foundUserID = false;
                int userIndex = -1;
                for (int i = 0; i < users.size(); i++) {
                    if (users.get(i).getUserID().equalsIgnoreCase(userID)) {
                        foundUserID = true;
                        userIndex = i;
                        break;
                    }
                }
                if (foundUserID == false) {
                    return isBuying = 2;
                }

                boolean foundProductID = false;
                int productIndex = -1;
                for (int i = 0; i < products.size(); i++) {
                    if (products.get(i).getProductID().equalsIgnoreCase(productID)) {
                        foundProductID = true;
                        productIndex = i;
                        break;
                    }
                }
                if (foundProductID == false) {
                    return isBuying = 3;
                }

                boolean foundMerchantID = false;
                int merchantIndex = -1;                     // extra end point 2 sales count
                for (int i = 0; i < merchants.size(); i++) {
                    if (merchants.get(i).getMerchantID().equalsIgnoreCase(merchantID)) {
                        foundMerchantID = true;
                        merchantIndex=i;                     // extra end point 2 sales count
                        break;
                    }
                }
                if (foundMerchantID == false) {
                    return isBuying = 4;
                }

                ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantStocks();

                boolean stockAvailable = false;

                int stockIndex=-1;
                for (int i = 0; i < merchantStocks.size(); i++) {
                    if (merchantStocks.get(i).getProductID().equalsIgnoreCase(productID) &&
                            merchantStocks.get(i).getMerchantID().equalsIgnoreCase(merchantID)
                            && merchantStocks.get(i).getStock() > 0) {
                        stockAvailable = true;
                        stockIndex = i;
                        break;
                    }
                }
                if (stockAvailable == false) {
                    return isBuying = 5;
                }


                if (users.get(userIndex).getBalance() >= products.get(productIndex).getPrice()){
                    merchantStocks.get(stockIndex).setStock(merchantStocks.get(stockIndex).getStock() - 1);
                    users.get(userIndex).setBalance(users.get(userIndex).getBalance() - products.get(productIndex).getPrice());

                    // extra end point 2 sales count
                    merchants.get(merchantIndex).setTotalProductsSold(merchants.get(merchantIndex).getTotalProductsSold()+1);

                    // for add loyalty point

                    if(products.get(productIndex).getPrice()>= 500 && products.get(productIndex).getPrice()<1000){
                        users.get(userIndex).setLoyaltyPoint(users.get(userIndex).getLoyaltyPoint() + 50);
                    }else if(products.get(productIndex).getPrice()>= 1000 && products.get(productIndex).getPrice()<2000){
                        users.get(userIndex).setLoyaltyPoint(users.get(userIndex).getLoyaltyPoint() + 100);
                    }else if(products.get(productIndex).getPrice()>= 2000){
                        users.get(userIndex).setLoyaltyPoint(users.get(userIndex).getLoyaltyPoint() + 200);
                    }
                    // end add loyalty point


                    return isBuying = 1;
                }
                return isBuying = 6;



            }



    // from 5 extra end point


    // by balance for user and one category

    public ArrayList<Product> getCheaperAlternatives(String userID, String productID) {

        ArrayList<Product> products = productService.getProducts();
        ArrayList<Product> cheaperProducts = new ArrayList<>();

        boolean foundUserID = false;
        int userIndex = -1;

        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserID().equalsIgnoreCase(userID)) {
                foundUserID = true;
                userIndex = i;
                break;
            }
        }

        if (foundUserID == false) {
            return null;
        }

        boolean foundProductID = false;
        int productIndex = -1;

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductID().equalsIgnoreCase(productID)) {
                foundProductID = true;
                productIndex = i;
                break;
            }
        }

        if (foundProductID == false) {
            return null;
        }

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCategoryID().equalsIgnoreCase(products.get(productIndex).getCategoryID())
                    && products.get(i).getPrice() < products.get(productIndex).getPrice()
                    && products.get(i).getPrice() <= users.get(userIndex).getBalance()) {

                cheaperProducts.add(products.get(i));
            }
        }

        return cheaperProducts;
    }

    // extra end point

    public ArrayList<Product> getByBalance(String userID){
                ArrayList<Product> products = productService.getProducts();
                ArrayList<Product> productsByBudget = new ArrayList<>();

                int userIndex=-1;
                for (int i=0;i<users.size();i++){
                    if (users.get(i).getUserID().equalsIgnoreCase(userID)){
                        userIndex=i;
                        break;
                    }
                }
                if (userIndex==-1){
                    return null;
                }

                for (int i=0;i<products.size();i++){
                        if (products.get(i).getPrice() <= users.get(userIndex).getBalance()){
                            productsByBudget.add(products.get(i));
                        }
                }

                return productsByBudget;

    }



    // first of extra end point

    public int changeLoyaltyPoint(String userID){

                int changeStatus;

                for (int i=0; i<users.size();i++){
                    if(users.get(i).getUserID().equalsIgnoreCase(userID)){

                        if (users.get(i).getLoyaltyPoint()>=200){
                            users.get(i).setBalance(users.get(i).getBalance()+250);
                            users.get(i).setLoyaltyPoint(0);
                            return changeStatus =1;
                        }
                        if (users.get(i).getLoyaltyPoint()>=100 && users.get(i).getLoyaltyPoint()<=199){
                            users.get(i).setBalance(users.get(i).getBalance()+100);
                            users.get(i).setLoyaltyPoint(0);
                            return changeStatus =2;
                        }
                        if (users.get(i).getLoyaltyPoint()<100){
                            return changeStatus =3;
                        }


                    }
                }
            return changeStatus = 4;
    }

    public int rechargeBalance(String userID, double amount){

        int isRecharged;

        if(amount <= 0){
            return isRecharged = 2;
        }

        for(int i=0; i<users.size(); i++){

            if(users.get(i).getUserID().equalsIgnoreCase(userID)){

                users.get(i).setBalance(users.get(i).getBalance() + amount);

                return isRecharged = 1;
            }
        }

        return isRecharged = 3;
    }



}
