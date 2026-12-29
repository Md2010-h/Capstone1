package com.example.Capstone1.Service;

import com.example.Capstone1.Model.Merchant;
import com.example.Capstone1.Model.MerchantStock;
import com.example.Capstone1.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantService {

    ArrayList<Merchant> merchants = new ArrayList<>();
    private final ProductService productService;

    public ArrayList<Merchant> getMerchants(){
        return merchants;
    }

    public boolean addMerchant(Merchant merchant) {
        boolean isAdded;
        for (int i=0;i<merchants.size();i++){
            if (merchants.get(i).getMerchantID().equalsIgnoreCase(merchant.getMerchantID())){
                return isAdded=false;
            }
        }
        merchant.setTotalProductsSold(0);
        merchants.add(merchant);
        return isAdded=true;
    }

    public boolean updateMerchant(String ID, Merchant merchant) {

        boolean isUpdated;
        for (int i = 0; i < merchants.size(); i++) {

            if (merchants.get(i).getMerchantID().equalsIgnoreCase(ID)) {
                merchant.setMerchantID(merchants.get(i).getMerchantID());
                merchants.set(i, merchant);
                return isUpdated= true;
            }
        }
        return isUpdated = false;
    }


    public boolean deleteMerchant(String ID) {

        boolean isDeleted;
        for (int i = 0; i < merchants.size(); i++) {

            if (merchants.get(i).getMerchantID().equalsIgnoreCase(ID)) {
                merchants.remove(i);
                return isDeleted= true;
            }
        }

        return isDeleted= false;
    }


    // extra end point


    // extra end point 2
    public String getTotalProductsSold(String merchantID) {


        for (int i = 0; i < merchants.size(); i++) {

            if (merchants.get(i).getMerchantID().equalsIgnoreCase(merchantID)) {
                int totalProductSold = merchants.get(i).getTotalProductsSold();
                return  merchants.get(i).getMerchantName() + " has sold " + totalProductSold +" products.";
            }
        }

        return null;
    }


}
