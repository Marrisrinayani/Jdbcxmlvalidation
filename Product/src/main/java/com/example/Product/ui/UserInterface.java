package com.example.Product.ui;

import com.example.Product.dao.*;
import com.example.Product.entity.Product;
import com.example.Product.service.ProductService;
import com.example.Product.service.ProductServiceImple;

import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {
        ProductService pd=new ProductServiceImple();
        Scanner sc=new Scanner(System.in);
        while(true)
        {
            System.out.println("\n1.Add");
            System.out.println("2.View All");
            System.out.println("3.Find By Id");
            System.out.println("4.Update");
            System.out.println("5.Delete");
            System.out.println("6.Sort by name");
            System.out.println("7: Product Exists");
            System.out.println("8: Contains key");
            System.out.println("9.Exit");
            System.out.print("Enter choice: ");
            int enter=sc.nextInt();
           switch(enter)
            {
                case 1:
                    System.out.print("Enter id:");
                    int Pid=sc.nextInt();
                    System.out.print("Enter name:");
                    String Pname=sc.next();
                    Product p=new Product(Pid,Pname);
                    pd.addProduct(p);
                    break;
                case 2:
                    System.out.println(pd.findAll());
                    break;
                case 3:
                    System.out.print("Enter id to find:");
                    int fid=sc.nextInt();
                    System.out.println(pd.findById(fid));
                    break;
                case 4:
                    System.out.print("Enter id to update:");
                    int uid = sc.nextInt();
                    System.out.print("Enter new name:");
                    String uname = sc.next();
                    Product up = new Product(uid, uname);
                    pd.update(up);
                    break;

                case 5:
                    System.out.print("Enter id to delete:");
                    int did=sc.nextInt();
                    pd.delete(did);
                    break;
                case 6:
                    System.out.println(pd.sortByName());
                    break;
                case 7:
                    System.out.print("Enter id to check:");
                    int eid=sc.nextInt();
                    System.out.println(pd.productExists(eid));
                    break;
                case 8:
                    System.out.print("Enter character to search in product name: ");
                    char ch = sc.next().charAt(0);
                    boolean result = pd.ContainsLike(ch);
                    System.out.println("Exists: " + result);
                    break;
                case 9:
                    System.exit(0);
            }

        }




    }
}
