package com.abhay.Ecomm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhay.Ecomm.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
