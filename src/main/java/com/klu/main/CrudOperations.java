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
		Session s=sf.openSession();
		Transaction tx=s.beginTransaction();
		//declare local vairables to store pname and pcost
		String name=  null;
		double cost=0.0;
		int quantity = 0;
		Product p=null;
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter no of records to be inserted:");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			sc.nextLine();
			System.out.println("Enter Product Name:");
			name=sc.nextLine();
			System.out.println("Enter Product cost: ");
			cost=sc.nextDouble();
			System.out.println("Enter Product quantity: ");
			quantity = sc.nextInt();
			p=new Product(name,cost);
			s.persist(p);
		}
		tx.commit();
		s.close();
		sf.close();
		sc.close();
		
		s = sf.openSession();
		Product product = s.find(Product.class, 1);
		System.out.println(product);
		s.close();
		
		s = sf.openSession();
		Product product1 = s.find(Product.class, 1);
		product1.setPname("potato");
		product1.setPcost(445);
		product1.setQuantity(20);
		s.merge(product1);
		//to make the change permanent we have to use transaction
		Transaction tx1 = s.beginTransaction();
		tx1.commit();
		s.close();
		
		s = sf.openSession();
		Product product3 = s.find(Product.class, 1);
		s.remove(product3);
		Transaction tx2 = s.beginTransaction();
		tx2.commit();
		s.close();
		sf.close();
	}
}