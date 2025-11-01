package com.learning.spring_demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;

import java.util.List;

@RestController
public class OverallController {


     @Autowired
     ProductService productService;

     @RequestMapping("/")
     public String greet() {

         return "<h1>Hello World</h1>";
     }
     @RequestMapping("/about")
     public String about() {
         return "I'm a guy";
     }

     @GetMapping("/products")
     public List<Product> products() {
         System.out.println("Products got");
         return productService.getProducts();
     }

    @PostMapping("/products")
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {

         System.out.println("Products add");

         productService.addProduct(product);

         URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(product.getId())
                .toUri();

         return ResponseEntity.created(location).body(product);
    }


     @GetMapping("/products/{ID}")
     public Product getProductByID(@PathVariable int ID) {
         return productService.getProductByID(ID);
     }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
    }


    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product updatedProduct) {
        return productService.updateProduct(id, updatedProduct);
    }

}
