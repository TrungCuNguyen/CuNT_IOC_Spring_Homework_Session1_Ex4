package com.example.product_management;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private List<Product> productList = new ArrayList<>();

    public ProductService() {
        Product product1 = new Product("1", "laptop", 1000);
        Product product2 = new Product("2", "keyboard", 1000);
        Product product3 = new Product("3", "mouse", 1000);
        productList.add(product1);
        productList.add(product2);
        productList.add(product3);
    }

    public List<Product> getAllProducts() {
        return productList;
    }
}