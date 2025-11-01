package com.learning.spring_demo;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    List<Product> products = new java.util.ArrayList<>(
            Arrays.asList(
                    new Product(1, "hi", 1),
                    new Product(2, "bye", 1)
            )
    );


    public List<Product> getProducts() {
        return products;
    }


    public Product getProductByID(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product with ID " + id + " could not be found.")

                );
    }

    public void addProduct(Product newProduct) {

        boolean exists = products.stream()
                .anyMatch(p -> p.getId() == newProduct.getId());

        if (exists) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, // 409 Conflict
                    "Product ID already exists: " + newProduct.getId()
            );
        }

        products.add(newProduct);
    }

    public void deleteProduct(int id) {
        boolean removed = products.removeIf(p -> p.getId() == id);

        if (!removed) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found: " + id
            );
        }
    }

    public Product updateProduct(int id, Product updatedProduct) {

        Product existing = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found: " + id
                ));

        existing.setName(updatedProduct.getName());
        existing.setPrice(updatedProduct.getPrice());
        return existing;
    }



}
