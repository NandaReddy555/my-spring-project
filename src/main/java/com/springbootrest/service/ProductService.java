package com.springbootrest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springbootrest.entity.Product;
import com.springbootrest.repository.ProductRepository;

@Service
public class ProductService {

	private ProductRepository repository;
	
	@Autowired
	public ProductService(ProductRepository repository) {
		this.repository=repository;
	}
	
	//i want to add a new product in to a table
     public Product addProduct(Product p1) {
    	 
    	 return repository.save(p1);
     }

	public List<Product> viewProduct() {
		return repository.findAll();
		
	}

	public Optional<Product> getProductById(int id) {
		Optional<Product> p1=repository.findById(id);
		if(p1.isPresent()) {
			return p1;
		}
		else {
			return null;
		}
	}

	public List<Product> getProductByPrice(int price) {
		return repository.getProductByPrice(price);
		
		
	}

	public String deleteProduct(int id) {
		Optional<Product> p1=repository.findById(id);
		if(p1.isPresent()) {
			repository.deleteById(id);
			return "Delete Id " + id + " Successfully";
		}
		else {
			return id+" is not exist";
		}	
	}

	

	public Product updateProduct(int id, Product newProduct) {
		        //product id is available
				//if available get product from db
				//modify the data using setters
			Optional<Product> p=repository.findById(id);
				if(p.isPresent()) {
					Product productfromdb=p.get();
					productfromdb.setPname(newProduct.getPname());
					productfromdb.setPrice(newProduct.getPrice());
					productfromdb.setQty(newProduct.getQty());
					return repository.save(productfromdb);
					
				}
				else {
					throw new RuntimeException("Invalid Product Id");
				}
	}
	
	

	}

	
		
		
	

	
     



