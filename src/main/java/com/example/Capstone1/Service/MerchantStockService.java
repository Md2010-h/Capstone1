package com.example.Capstone1.Service;


import com.example.Capstone1.Model.Merchant;
import com.example.Capstone1.Model.MerchantStock;
import com.example.Capstone1.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();

    private final ProductService productService;
    private final MerchantService merchantService;

    public ArrayList<MerchantStock> getMerchantStocks(){
        return merchantStocks;
    }

    public int addMerchantStock(MerchantStock merchantStock) {
        int isAddedMerchantStock;
        ArrayList<Merchant> merchants = merchantService.getMerchants();
        ArrayList<Product> products = productService.getProducts();

        for (int i=0;i<merchantStocks.size();i++){
            if(merchantStocks.get(i).getMerchantStockID().equalsIgnoreCase(merchantStock.getMerchantStockID())){
                return isAddedMerchantStock=4;
            }
        }
        for (int i=0;i<merchantStocks.size();i++){
            if(merchantStocks.get(i).getProductID().equalsIgnoreCase(merchantStock.getProductID())
            && merchantStocks.get(i).getMerchantID().equalsIgnoreCase(merchantStock.getMerchantID())){
                return isAddedMerchantStock=5;
            }
        }




        boolean foundProductID=false;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductID().equalsIgnoreCase(merchantStock.getProductID())) {
                foundProductID=true;
                break;
            }
        }
        if (foundProductID ==false){
            return isAddedMerchantStock=2;
        }

        boolean foundMerchantID=false;
        for (int i = 0; i < merchants.size(); i++) {
            if (merchants.get(i).getMerchantID().equalsIgnoreCase(merchantStock.getMerchantID())) {
                foundMerchantID=true;
                break;
            }
        }
        if (foundMerchantID==false){
            return isAddedMerchantStock = 3;
        }


        if(merchantStock.getStock()<=10){
            return isAddedMerchantStock=0;
        }

        merchantStocks.add(merchantStock);
        return isAddedMerchantStock=1;

    }


    public boolean updateMerchantStock(String ID, MerchantStock merchantStock) {

        boolean isUpdated;
        for (int i = 0; i < merchantStocks.size(); i++) {

            if (merchantStocks.get(i).getMerchantStockID().equalsIgnoreCase(ID)) {
                merchantStock.setMerchantStockID(merchantStocks.get(i).getMerchantStockID());
                merchantStocks.set(i, merchantStock);
                return isUpdated= true;
            }
        }
        return isUpdated = false;
    }

    public boolean deleteMerchantStock(String ID) {

        boolean isDeleted;
        for (int i = 0; i < merchantStocks.size(); i++) {

            if (merchantStocks.get(i).getMerchantStockID().equalsIgnoreCase(ID)) {
                merchantStocks.remove(i);
                return isDeleted= true;
            }
        }

        return isDeleted= false;
    }


    // extra end point


    public int addStockProduct(String productID,String merchantID, int amount) {
        int isIncreaseStock;

        if (amount < 1) {
            return isIncreaseStock = 0;
        }

        ArrayList<Merchant> merchants = merchantService.getMerchants();
        ArrayList<Product> products = productService.getProducts();

        boolean foundProductID=false;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductID().equalsIgnoreCase(productID)) {
                foundProductID=true;
                break;
            }
        }
        if (foundProductID ==false){
            return isIncreaseStock=2;
        }

        boolean foundMerchantID=false;
        for (int i = 0; i < merchants.size(); i++) {
            if (merchants.get(i).getMerchantID().equalsIgnoreCase(merchantID)) {
                foundMerchantID=true;
                break;
            }
        }
        if (foundMerchantID==false){
            return isIncreaseStock = 3;
        }


        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getMerchantID().equalsIgnoreCase(merchantID)
                    && merchantStocks.get(i).getProductID().equalsIgnoreCase(productID)) {
                merchantStocks.get(i).setStock(merchantStocks.get(i).getStock() + amount);
                return isIncreaseStock =1;
            }
        }
        return isIncreaseStock = 4;

    }


    public ArrayList<MerchantStock> getLowStock(){

        ArrayList<MerchantStock> lowStock = new ArrayList<>();

        for(int i=0; i<merchantStocks.size(); i++){

            if(merchantStocks.get(i).getStock() <= 5){

                lowStock.add(merchantStocks.get(i));
            }
        }

        return lowStock;
    }



//        for (int i = 0; i < products.size(); i++) {
//            if (products.get(i).getProductID().equalsIgnoreCase(productID)) {
//                for (int j = 0; j < merchants.size(); j++) {
//                    if (merchants.get(j).getMerchantID().equalsIgnoreCase(merchantID)) {
//                        merchantStocks.get(j).setStock(merchantStocks.get(j).getStock() + amount);
//                        return isIncreaseStock = 1;
//                    }
//                    return isIncreaseStock = 3;
//                }
//            }
//            return isIncreaseStock = 2;
//        }

//        return isIncreaseStock = 4;
//    }

//        for (int i=0;i<merchantStocks.size();i++){
//            if (merchantStocks.get(i).getProductID().equalsIgnoreCase(productID) && merchantStocks.get(i).getMerchantID().equalsIgnoreCase(merchantID)){
//
//                // logic here
//                merchantStocks.get(i).setStock(merchantStocks.get(i).getStock() + amount);
//                return isIncreaseStock = true;
//
//            }
//        }
//
//        return isIncreaseStock = false;
//



}
