package com.org.phasezero_catalog_service.doa;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.org.phasezero_catalog_service.entity.Product;
import com.org.phasezero_catalog_service.repository.ProductRepository;

@Repository
public class ProductDao {
	
	@Autowired
	private ProductRepository productRepository;
	
	
	public Product addProduct(Product product) {
		
		 return productRepository.save(product);
	} 
	
	
	
	public List<Product> getAllProductDao(){
		
		    return  productRepository.findAll();
	}
	
	
	
	
	public Product getProductByID(long id) {
		
		Optional<Product> pro=productRepository.findById((long) id);
		
		if(pro.isPresent()) {
			return pro.get();
					
		}
		
		return null;
		
	}
	

}
