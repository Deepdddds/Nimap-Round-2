package io.project.demo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;

import io.project.demo.bo.Response;
import io.project.demo.entity.Category;
import io.project.demo.entity.Product;

public interface ProductService {

	 Response getAllProducts(Pageable pageable) throws Exception;
	
	 void addProduct(Product product) throws Exception;
	 
	  
	 Product findProductById(int id) throws Exception;
	 
	 void deleteProductById(int id) throws Exception;
	 
	 
	 void updateProduct(int id,Product product)throws Exception;
}
