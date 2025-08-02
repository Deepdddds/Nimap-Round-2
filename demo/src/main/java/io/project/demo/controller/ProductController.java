package io.project.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.SortDefault;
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
import io.project.demo.entity.Product;
import io.project.demo.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	    @Autowired
	    private ProductService productService;

	    @GetMapping("/")
	    public ResponseEntity<Response> getProducts(
	        @RequestParam(defaultValue = "0" ,required=false) int page,
	        @RequestParam(defaultValue = "10", required = false) int pageSize
	    ) throws Exception {

	        Pageable pageable = PageRequest.of(page, pageSize);
	        Response response = productService.getAllProducts(pageable);

	        response.setMessage("Fetch successful");

	        return ResponseEntity.ok(response);
	    }

	
	  
	    
	    @PostMapping("/addProduct")
	    public ResponseEntity<Response> addProduct(@RequestBody Product product)throws Exception
	    {
	    	productService.addProduct(product);
	    	Response response=new Response();
	    	response.setMessage("added Sucessfully");
	    	return ResponseEntity.ok(response);
	    }
	    
	    @GetMapping("/findProductById/{id}")
	    public ResponseEntity<Response> findProductById(@PathVariable int id)throws Exception
	    {
	    	Response response=new Response();
	    	response.setResult(productService.findProductById(id));
	    	response.setMessage("findbyid Sucessfully");
	    	return ResponseEntity.ok(response);
	    	
	    }
	    
	    @DeleteMapping("/deleteProductById/{id}")
	    public ResponseEntity<Response> deleteProductById(@PathVariable int id)throws Exception
	    {
	    	productService.deleteProductById(id);
	    	Response response=new Response();
	    	 
	    	response.setMessage("delete Sucessfully");
	    	return ResponseEntity.ok(response);
	    	
	    }
	    
	    @PutMapping("/updateProductById/{id}")
	    public ResponseEntity<Response> updateProductById(
	            @PathVariable int id,
	            @RequestBody Product product) throws Exception {

	        productService.updateProduct(id, product);

	        Response response = new Response();
	        response.setMessage("Update successful");

	        return ResponseEntity.ok(response);
	    }

}
