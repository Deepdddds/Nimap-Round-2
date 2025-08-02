package io.project.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.project.demo.bo.Response;
import io.project.demo.entity.Category;
import io.project.demo.service.CategoryService;

@RestController
@RequestMapping("/category")
public class CategoryController {

	    @Autowired
		CategoryService categoryService;
	
	    
	    
	    @GetMapping("/")
	    public ResponseEntity<Response> getProducts(
	        @RequestParam(defaultValue = "0" ,required=false) int page,
	        @RequestParam(defaultValue = "10", required = false) int pageSize
	    ) throws Exception {

	        Pageable pageable = PageRequest.of(page, pageSize);
	        Response response = categoryService.getAllCategory(pageable);

	        response.setMessage("Fetch successful");

	        return ResponseEntity.ok(response);
	    }

	    
	    
	    
	  @PostMapping("/addCategory")
	    public ResponseEntity<Response> addCategory(@RequestBody Category category)throws Exception
	    {
	    	categoryService.addCategory(category);
	    	Response response=new Response();
	    	response.setMessage("added Sucessfully");
	    	return ResponseEntity.ok(response);
	    }
	  
	  @GetMapping("/findcategoryById/{id}")
	    public ResponseEntity<Response> findProductById(@PathVariable int id)throws Exception
	    {
	    	Response response=new Response();
	    	response.setResult(categoryService.findCategoryById(id));
	    	response.setMessage("find by id Sucessfully");
	    	return ResponseEntity.ok(response);
	    	
	    }
	  
	  @DeleteMapping("/deleteCategoryById/{id}")
	    public ResponseEntity<Response> deleteCategoryById(@PathVariable int id)throws Exception
	    {
	    	categoryService.deleteByCategory(id);
	    	Response response=new Response();
	    	 
	    	response.setMessage("delete Sucessfully");
	    	return ResponseEntity.ok(response);
	    	
	    }
	  
	  @PutMapping("/updateCategoryById/{id}")
	  public ResponseEntity<Response> updateCategory(@PathVariable int id, @RequestBody Category category) throws Exception {
	      categoryService.updateCategory(id, category);
	      Response response = new Response();
	      response.setMessage("Category updated successfully");
	      return ResponseEntity.ok(response);
	  }

}
