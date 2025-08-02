package io.project.demo.serviceImpl;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import io.project.demo.bo.Response;

import org.springframework.data.domain.Page;

import io.project.demo.entity.Category;
import io.project.demo.entity.Product;
import io.project.demo.repository.CategoryRepository;
import io.project.demo.repository.ProductRepository;
import io.project.demo.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService{

	
	   @Autowired
	    private ProductRepository productRepository;
	    private CategoryRepository categoryRepository;
	 
	   
	   public  Response getAllProducts(Pageable pageable) throws Exception{
		   Page<Product> page=productRepository.findAll(pageable);
		   	Response response=new Response();
			response.setResult(page.getContent());
			 
	        return response;
	    }



	@Override
	public void addProduct(Product product) throws Exception {
		productRepository.save(product);
		
	}



	@Override
	public Product findProductById(int id) throws Exception{
		Product product=productRepository.findProductById(id);
		 
		 return product;
		 
	}



	@Override
	public void deleteProductById(int id) throws Exception {
		 
		Product product=findProductById(id);
		
		productRepository.delete(product);
		
	}



	@Override
	public void updateProduct(int id, Product updatedProduct) throws Exception {
	    Product existingProduct = findProductById(id);
	    
	    if (existingProduct == null) {
	        throw new Exception("Product not found with id: " + id);
	    }

 
	    existingProduct.setName(updatedProduct.getName());
	    existingProduct.setDescription(updatedProduct.getDescription());
	    existingProduct.setPrice(updatedProduct.getPrice());
	    existingProduct.setQuantity(updatedProduct.getQuantity());
	    existingProduct.setInStock(updatedProduct.getInStock());

	    productRepository.save(existingProduct);
	}

	   
	   
}
