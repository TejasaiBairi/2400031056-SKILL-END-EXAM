package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert Record");
        System.out.println("2. Delete Record");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        session.beginTransaction();

        if(choice == 1) {

            Library lib = new Library();
            lib.setName("Java Book");
            lib.setDescription("Hibernate Guide");
            lib.setDate(new Date());
            lib.setStatus("Available");

            session.save(lib);
            System.out.println("Record Inserted");

        } else if(choice == 2) {

            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            Library lib = session.get(Library.class, id);

            if(lib != null) {
                session.delete(lib);
                System.out.println("Record Deleted");
            } else {
                System.out.println("Record not found");
            }
        }

        session.getTransaction().commit();
        session.close();
        factory.close();
    }
}