package com.example.billing_software.service;

import com.example.billing_software.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    public List<Product> plist = new ArrayList<>();
//Get product list
//Get product by ID
//Delete product

//    Add new product
    public void addProduct(String name, double price, int stockQuantity){
        Product p = new Product(name, price, stockQuantity);
        System.out.println(p.getId());
        plist.add(p);

//        return p;
    }

    //Update product price & stock
    public boolean updatePrice(String id, double price){
//        p.setPrice(price);
        for (Product product : plist) {
            if (product.getId().equals(id)) {
                product.setPrice(price);
                return true;
            }
        }
        return false;
    }

    public List<Product> printProduct(){
//        System.out.println(plist);
        return plist;
    }
}
