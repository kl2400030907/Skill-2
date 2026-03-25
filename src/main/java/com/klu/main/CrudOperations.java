package com.klu.main;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klu.entity.Product;

public class CrudOperations {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session s = sf.openSession();

        Scanner sc = new Scanner(System.in);

        //  INSERT
        Transaction tx = s.beginTransaction();

        System.out.println("Enter number of products:");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            sc.nextLine();

            System.out.println("Enter name:");
            String name = sc.nextLine();

            System.out.println("Enter description:");
            String desc = sc.nextLine();

            System.out.println("Enter price:");
            double price = sc.nextDouble();

            System.out.println("Enter quantity:");
            int qty = sc.nextInt();

            Product p = new Product(name, desc, price, qty);
            s.persist(p);
        }

        tx.commit();

        //  READ
        Product p1 = s.find(Product.class, 1);
        System.out.println("Fetched: " + p1);

        //  UPDATE
        Transaction tx1 = s.beginTransaction();

        Product p2 = s.find(Product.class, 1);
        p2.setPrice(9999);
        p2.setQuantity(50);

        tx1.commit();

        //  DELETE
        Transaction tx2 = s.beginTransaction();

        Product p3 = s.find(Product.class, 1);
        if (p3 != null) {
            s.remove(p3);
        }

        tx2.commit();

        s.close();
        sf.close();
    }
}