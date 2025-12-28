package com.sharma.simplewebApp.service;

import com.sharma.simplewebApp.model.Product;
import com.sharma.simplewebApp.repository.ProductRepo;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Getter
@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

//    List<Product> products= new ArrayList<>(
//            Arrays.asList(
//                    new Product(101,"Iphone",50000),
//                    new Product(102,"Samsung",45000),
//                    new Product(103,"Nothing",20000))
//    );

    public List<Product> getProducts(){
        return repo.findAll();
    }

    public Product getProductByid(int proId) {
        return repo.findById(proId).orElse(null);
    }

    public void addProduct(Product prod) {
        repo.save(prod);
    }

    public void updateProduct(Product prod) {
        repo.save(prod);
    }

    public void deleteProduct(int proId) {
        repo.deleteById(proId);
    }
}
