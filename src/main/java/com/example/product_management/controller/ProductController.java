package com.example.product_management.controller;

import com.example.product_management.Model.ProductModel;
import com.example.product_management.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    //create function Api
    @PostMapping("/add-product")
    public ProductModel addProduct(@Valid @RequestBody ProductModel product) {
        return service.addProduct(product);
    }

    //display product
    @GetMapping("/products")
    public List<ProductModel> getProducts() {
        return service.getProducts();
    }

    @PutMapping("/products/{id}")
    public ProductModel updateProduct(@PathVariable String id, @RequestBody ProductModel product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/products/{id}")
    public ProductModel deleteProduct(@PathVariable String id) {
        return service.deleteProduct(id);
    }
}




