package io.project.demo.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import io.project.demo.bo.Response;
import io.project.demo.entity.Category;
import io.project.demo.entity.Product;
import io.project.demo.repository.CategoryRepository;
import io.project.demo.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{

	  @Autowired
	   private CategoryRepository categoryRepository;
	  
	  public  Response getAllCategory(Pageable pageable) throws Exception{
		   Page<Category> page=categoryRepository.findAll(pageable);
		   	Response response=new Response();
			response.setResult(page.getContent());
			 
	        return response;
	    }
	  
		@Override
		public void addCategory(Category category) throws Exception {
			 
			categoryRepository.save(category);
		}
		
		@Override
		public Category findCategoryById(int id) throws Exception{
			Category category=categoryRepository.findCategoryById(id);
			 return category;
			 
		}

		@Override
		public void deleteByCategory(int id) throws Exception {
			Category category=findCategoryById(id);
			categoryRepository.delete(category);
			
		}

		@Override
		public void updateCategory(int id, Category category) throws Exception {
		    Category existingCategory = findCategoryById(id);
		    existingCategory.setName(category.getName());
		    
		    categoryRepository.save(existingCategory);
		}

}
