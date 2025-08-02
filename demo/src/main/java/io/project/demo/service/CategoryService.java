package io.project.demo.service;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;

import io.project.demo.bo.Response;
import io.project.demo.entity.Category;

public interface CategoryService {

	Response getAllCategory(Pageable pageable) throws Exception;
	 void addCategory(Category category) throws Exception;
	 Category findCategoryById(int id) throws Exception;
	 void deleteByCategory(int id) throws Exception;
	 void updateCategory(int id ,Category category) throws Exception;
}
