package com.giabao.storeapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.giabao.storeapi.models.Products;

public interface ProductsRepository extends JpaRepository<Products, Integer>{
   
}
