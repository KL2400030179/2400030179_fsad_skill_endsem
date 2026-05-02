package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Scanner sc = new Scanner(System.in);
        try {
            // Insert a new Product
            Session session = factory.openSession();
            Transaction tx = session.beginTransaction();
            Product p = new Product();
            p.setName("Laptop");
            p.setDescription("Gaming Laptop");
            p.setDate(new Date());
            p.setStatus("Available");
            p.setPrice(1200.0);
            p.setQuantity(10);
            session.save(p);
            tx.commit();
            session.close();
            System.out.println("Inserted Product: " + p);

            // Update Product by ID
            System.out.print("Enter Product ID to update: ");
            int id = sc.nextInt();
            session = factory.openSession();
            tx = session.beginTransaction();
            Product prod = session.get(Product.class, id);
            if (prod != null) {
                System.out.print("Enter new name: ");
                sc.nextLine(); // consume newline
                String newName = sc.nextLine();
                System.out.print("Enter new status: ");
                String newStatus = sc.nextLine();
                prod.setName(newName);
                prod.setStatus(newStatus);
                session.update(prod);
                tx.commit();
                System.out.println("Updated Product: " + prod);
            } else {
                System.out.println("Product not found.");
                tx.rollback();
            }
            session.close();
        } finally {
            factory.close();
            sc.close();
        }
    }
}
