package com.example.product_management.Repository;

import com.example.product_management.Model.ProductModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepo extends MongoRepository<ProductModel,String> {
}
