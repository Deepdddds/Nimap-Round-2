package io.project.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import io.project.demo.entity.Product;

public interface ProductRepository  extends JpaRepository<Product,Integer>{

	 
	
	@Query(value = "SELECT * FROM product WHERE id = :id", nativeQuery = true)
	Product findProductById(@Param("id") int id);
	
 
}
