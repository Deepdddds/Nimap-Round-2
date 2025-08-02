package io.project.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import io.project.demo.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer>{

	
	@Query(value = "SELECT * FROM category WHERE id = :id", nativeQuery = true)
	Category findCategoryById(@Param("id") int id);
}
