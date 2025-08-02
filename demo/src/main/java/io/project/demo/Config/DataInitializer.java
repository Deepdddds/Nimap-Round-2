package io.project.demo.Config;

import io.project.demo.entity.Category;
import io.project.demo.entity.Product;
import io.project.demo.repository.CategoryRepository;
import io.project.demo.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(CategoryRepository categoryRepo, ProductRepository productRepo) {
        return args -> {
            Random random = new Random();

            // Step 1: Generate Random Categories
            List<Category> categoryList = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                Category category = new Category();
                category.setName("Category-" + (char) (65 + i));  // A, B, C, D, E
                categoryList.add(category);
            }
            categoryRepo.saveAll(categoryList);

            // Step 2: Generate Random Products
            List<Product> products = new ArrayList<>();
            for (int i = 0; i < 100; i++) {
                Product product = new Product();

                // Generate random name: "Item-XYZ"
                String name = "Item-" + (char) (random.nextInt(26) + 'A') + (char) (random.nextInt(26) + 'A');

                // Generate random description
                String description = "Description for " + name;

                // Random price between 100.0 and 1000.0
                double price = 100.0 + (900.0 * random.nextDouble());

                // Random quantity between 1 and 100
                int quantity = random.nextInt(100) + 1;

                // Random inStock
                boolean inStock = random.nextBoolean();

                // Random category from saved ones
                Category randomCategory = categoryList.get(random.nextInt(categoryList.size()));

                product.setName(name);
                product.setDescription(description);
                product.setPrice(Math.round(price * 100.0) / 100.0);  // rounded to 2 decimals
                product.setQuantity(quantity);
                product.setInStock(inStock);
                product.setCategory(randomCategory);

                products.add(product);
            }

            productRepo.saveAll(products);
        };
    }
}
