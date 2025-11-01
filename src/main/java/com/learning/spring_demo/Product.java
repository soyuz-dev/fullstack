package com.learning.spring_demo;


import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Product {

    public Product(){}

    private int id;
    private String name;
    private int price;

}
