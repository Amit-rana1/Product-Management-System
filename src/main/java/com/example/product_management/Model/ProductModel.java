package com.example.product_management.Model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection="products")
public class ProductModel {
    @Id

    private String id;
    @NotBlank(message = "name can not be blank")
    private String name;
    @Min(value = 1,message = "aukaat me")
    @Max(value = 200000,message = "not fo you")
    private String price;
    private int productQuantity;

}
