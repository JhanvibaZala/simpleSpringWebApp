package com.jhanviba.simpleWebApp.service;

import com.jhanviba.simpleWebApp.model.Product;
import com.jhanviba.simpleWebApp.repository.ProductRepo;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;

//    dummy data
//    List<Product> products = new ArrayList<>(Arrays.asList(
//            new Product(101,"IPhone",50000),
//            new Product(102,"Canon Camera", 70000),
//            new Product(103,"Sony Mic", 10000)
//    ));

//    returns the products
    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product prod) {
        repo.save(prod);
    }

    public void updateProduct(Product prod) {
//        to get index
//        int idx = 0;
//        for(int i=0;i< products.size();i++)
//            if(products.get(i).getProdId() == prod.getProdId())
//                idx = i;
//        products.set(idx, prod);
        repo.save(prod);
    }

    public void deleteProduct(int prodId) {
        //        to get index
//        int idx = 0;
//        for(int i=0;i< products.size();i++)
//            if(products.get(i).getProdId() == prodId)
//                idx = i;
//        products.remove(idx);
        repo.deleteById(prodId);
    }
}
