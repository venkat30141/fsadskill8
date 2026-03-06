package com.klu.springmvc.controller;

import com.klu.springmvc.entity.Product;
import com.klu.springmvc.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // 1️⃣ Search by Category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repository.findByCategory(category);
    }

    // 2️⃣ Filter by Price Range
    @GetMapping("/filter")
    public List<Product> filterByPrice(@RequestParam double min,
                                       @RequestParam double max) {
        return repository.findByPriceBetween(min, max);
    }

    // 3️⃣ Get Sorted Products
    @GetMapping("/sorted")
    public List<Product> getSortedProducts() {
        return repository.getAllProductsSortedByPrice();
    }

    // 4️⃣ Get Expensive Products
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price) {
        return repository.getProductsAbovePrice(price);
    }
}