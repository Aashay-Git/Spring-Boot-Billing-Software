package com.example.billing_software;

import com.example.billing_software.model.Product;
import com.example.billing_software.service.ProductService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BillingSoftwareApplication {

	public static void main(String[] args) {
		SpringApplication.run(BillingSoftwareApplication.class, args);

//		ProductService ps = new ProductService();
//		ps.addProduct("abcd", 201, 10);
////		System.out.println(ps.printProduct());
//		ps.printProduct();
//
////		ps.updatePrice(ps.plist.get(0), 900);
//
//		ps.printProduct();
	}
}
