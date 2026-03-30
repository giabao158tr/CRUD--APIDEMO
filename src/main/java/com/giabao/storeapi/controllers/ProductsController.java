package com.giabao.storeapi.controllers;

import java.util.*;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.giabao.storeapi.models.ProductDTO;
import com.giabao.storeapi.models.Products;
import com.giabao.storeapi.repositories.ProductsRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductsController {
	
	  @Autowired
      private ProductsRepository repo;
      @GetMapping
      public List<Products> getProducts() {
    	  return repo.findAll();
      }
      @GetMapping("/{id}")
      public ResponseEntity <Products> getProduct(@PathVariable int id) {
    	Products product = repo.findById(id).orElse(null);
    	if (product == null) {
    		return ResponseEntity.notFound().build();
    	}
		return ResponseEntity.ok(product);
    	  
      }
      
      @PostMapping
      public ResponseEntity<Object> createProduct(
          @Valid @RequestBody ProductDTO productDto,
          BindingResult result
      ) {
          if (result.hasErrors()) {
              var errorsList = result.getAllErrors();
              var errorsMap = new HashMap<String, String>();

              for (int i = 0; i < errorsList.size(); i++) {
                  var error = (FieldError) errorsList.get(i);
                  errorsMap.put(error.getField(), error.getDefaultMessage());
              }

              return ResponseEntity.badRequest().body(errorsMap);
          }
          
          Products product = new Products();
          product.setName(productDto.getName());
          product.setBrand(productDto.getBrand());
          product.setCategory(productDto.getCategory());
          product.setPrice(productDto.getPrice());
          product.setDescription(productDto.getDescription());
          product.setCreateAt(new Date());
          repo.save(product);
          return ResponseEntity.ok(product);
      }
     
      @PutMapping("/{id}")
  	public ResponseEntity<Object> updateProduct(
  		@PathVariable int id,
  		@Valid @RequestBody ProductDTO productDto,
  		BindingResult result
  	) {
  		// Kiểm tra validation
  		if (result.hasErrors()) {
  			var errorsList = result.getAllErrors();
  			var errorsMap = new HashMap<String, String>();

  			for (int i = 0; i < errorsList.size(); i++) {
  				var error = (FieldError) errorsList.get(i);
  				errorsMap.put(error.getField(), error.getDefaultMessage());
  			}

  			return ResponseEntity.badRequest().body(errorsMap);
  		}
  		
  		// Kiểm tra sản phẩm có tồn tại không
  		Products existingProduct = repo.findById(id).orElse(null);
  		if (existingProduct == null) {
  			return ResponseEntity.notFound().build();
  		}
  		
  		// Cập nhật thông tin
  		existingProduct.setName(productDto.getName());
  		existingProduct.setBrand(productDto.getBrand());
  		existingProduct.setCategory(productDto.getCategory());
  		existingProduct.setPrice(productDto.getPrice());
  		existingProduct.setDescription(productDto.getDescription());
  		// Không cập nhật createAt, giữ nguyên ngày tạo
  		
  		repo.save(existingProduct);
  		return ResponseEntity.ok(existingProduct);
  	}
      
      @DeleteMapping("/{id}")
  	public ResponseEntity<Object> deleteProduct(@PathVariable int id) {
  		// Kiểm tra sản phẩm có tồn tại không
  		Products existingProduct = repo.findById(id).orElse(null);
  		if (existingProduct == null) {
  			return ResponseEntity.notFound().build();
  		}
  		
  		// Xóa sản phẩm
  		repo.deleteById(id);
  		
  		// Trả về thông báo thành công
  		Map<String, String> response = new HashMap<>();
  		response.put("message", "Product with id " + id + " has been deleted successfully");
  		return ResponseEntity.ok(response);
  	}
  	
      
}
