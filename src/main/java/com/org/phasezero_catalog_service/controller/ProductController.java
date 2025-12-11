package com.org.phasezero_catalog_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.org.phasezero_catalog_service.doa.ProductDao;
import com.org.phasezero_catalog_service.entity.Product;
import com.org.phasezero_catalog_service.resopn_sestructure.ResponseStructure;

@RestController
public class ProductController {
	
	@Autowired
	ProductDao dao;
	
	
	@PostMapping("/products")
	public ResponseEntity<ResponseStructure<Product>> addProductController(@RequestBody Product product) {
		
		 Product prod=dao.addProduct(product);
		 
		 ResponseStructure<Product> rs = new ResponseStructure<Product>();
		 
		
		 rs.setStatusCode(HttpStatus.ACCEPTED.value());
		 rs.setMessage("data is saved..");
		 rs.setData(prod);
		 
		 
		 
		 return new ResponseEntity<ResponseStructure<Product>>(rs,HttpStatus.ACCEPTED);
		 
		 
		 
	}
	
	
	@GetMapping("/products")
	
	public List<Product> getAllProduct(){
		
	  return 	dao.getAllProductDao();
	}
	
	
	@GetMapping("/products/{id}")
	public Product getProductByID(@PathVariable long id) {
		
	  return 	dao.getProductByID(id);
		
	}
	
	
	
	
	
	
	
}
