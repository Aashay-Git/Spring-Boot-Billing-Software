package com.example.billing_software.controller;


import com.example.billing_software.model.Product;
import com.example.billing_software.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @PostMapping("/add")
    public boolean addProduct(@RequestBody Product product){
        try{
            productService.addProduct(product.getName(), product.getPrice(), product.getStockQuantity());
            return true;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/get-all-products")
    public List<Product> getAllProducts(){
        try{
            return productService.printProduct();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @PutMapping("/update/{id}")
    public Boolean update(@PathVariable String id, @RequestBody double price){
        try{
            return productService.updatePrice(id, price);
//            return true;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
