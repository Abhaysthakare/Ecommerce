package com.abhay.Ecomm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhay.Ecomm.model.Product;
import com.abhay.Ecomm.repo.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepository;
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findAll();
		
	}
	public Product getProductById(Long id) {
		// TODO Auto-generated method stub
		return productRepository.findById(id).orElse(null);
	}
	public Product addProduct(Product product) {
		// TODO Auto-generated method stub
		return productRepository.save(product);
	}
	public void deleteProduct(Long id) {
		// TODO Auto-generated method stub
		productRepository.deleteById(id);
	}
	

}
