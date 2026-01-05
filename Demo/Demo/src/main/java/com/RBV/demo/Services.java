package com.RBV.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class Services {
    List<Product> products= new ArrayList<>(Arrays.asList(new Product(101, "iPhone", 50000), new Product(102, "Mic", 2000), new Product(103, "Bra", 1696)));
    public List<Product> getProducts(){
        return products;
    }
    public Product getProductById(int prodId){  
        return products.stream().filter(p -> p.getProdId() == prodId).findFirst().orElse(new Product(0, "None", 0));
    }
    public void addProduct(Product prod){
        System.out.println(prod);
        products.add(prod);
    }

    public void updateProduct(Product p) {
        int index;
        for(index = 0; index < products.size(); index++){
            if(products.get(index).getProdId() == p.getProdId()){
                break;
            }
        }
        products.set(index, p);
    }

    public void deleteProduct(int prodId) {
        int index;
        for(index = 0; index < products.size(); index++){
            if(products.get(index).getProdId() == prodId){
                break;
            }
        }
        products.remove(index);
    }
}
