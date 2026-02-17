package com.example.Product.service;

import com.example.Product.dao.Productdao;
import com.example.Product.dao.ProductdaoImple;
import com.example.Product.entity.Product;

import java.util.List;

public class ProductServiceImple implements ProductService{
    Productdao dao = new ProductdaoImple();

    @Override
    public List<Product> findAll() {
        return dao.findAll();
    }

    @Override
    public Product findById(int id) {
        if(id<=0){
            System.out.println("Invalid Id");
            return null;

        }
        return dao.findById(id);

    }

    @Override
    public void addProduct(Product p) {
        if(p==null || p.getPid()<=0||  p.getPname()==null || dao.productExists(p.getPid())){
            System.out.println("Invalid Product");
            return;
        }
        else {
            dao.addProduct(p);
            System.out.println("Added successfully");
        }

    }

    @Override
    public void update(Product p) {

        if(!dao.productExists(p.getPid()) || p.getPname() == null){
            System.out.println("Product not found or Invalid Product");
            return;
        }
        dao.update(p);
        System.out.println("Updated successfully");
    }

    @Override
    public void delete(int id) {
        if(!dao.productExists(id)){
            System.out.println(" Product not found");
            return;
        }
        dao.delete(id);
        System.out.println("Deleted successfully");
    }

    @Override
    public boolean sortByName() {
        return dao.sortByName();
    }

    @Override
    public boolean productExists(int id) {
        return dao.productExists(id);
    }

    @Override
    public boolean ContainsLike(char c) {
        return dao.ContainsLike(c);
    }
}
