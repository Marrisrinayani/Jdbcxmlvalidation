package com.example.Product.dao;

import com.example.Product.entity.Product;

import java.util.List;

public interface Productdao {
    List<Product> findAll();
    Product findById(int id);
    void addProduct(Product p);
    void update(Product p);
    void delete(int id);
    boolean sortByName();
    boolean productExists(int id);
    boolean ContainsLike(char c);

//    boolean existsById(int eid);
}
