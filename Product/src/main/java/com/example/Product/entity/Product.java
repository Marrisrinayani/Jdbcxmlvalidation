package com.example.Product.entity;

public class Product {
    int pid;
    String pname;
    public Product() {

    }

    public Product(int pid, String pname) {
        this.pid = pid;
        this.pname = pname;
    }
    public Product(String pname) {
        this.pname = pname;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }


    @Override
    public String toString() {
        return "Product{" +
                "pid=" + pid +
                ", pname='" + pname + '\'' +
                '}';
    }

}
