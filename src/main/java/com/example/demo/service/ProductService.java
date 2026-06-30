package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepo;
import org.springframework.stereotype.Service;

//import java.util.ArrayList;
//import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

//    List<Product> products= new ArrayList<>(Arrays.asList(new Product(101, "iPhone", 200000),
//            new Product (102, "ViVi X300", 200000),
//            new Product (103, "Nothing", 12000)));

    private ProductRepo repo;

    public ProductService(ProductRepo repo){
        this.repo= repo;
    }

    public List<Product> getProducts(){
     return repo.findAll();
    }

    public Product getProductsById(int prodId) {
     return repo.findById(prodId).orElse(null);
    }

    public void addProduct(Product prod){
     repo.save(prod);
    }

    public void updateProduct(Product prod) {
      repo.save(prod);
         }

    public void deleteProduct(int prodId) {
        repo.deleteById(prodId);
    }
}
