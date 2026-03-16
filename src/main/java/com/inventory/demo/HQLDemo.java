package com.inventory.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

import java.util.List;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {

            sortProductsByPriceAscending(session);
            sortProductsByPriceDescending(session);
            sortProductsByQuantityDescending(session);

        } finally {

            session.close();
            factory.close();
        }
    }

    public static void sortProductsByPriceAscending(Session session) {

        String hql = "FROM Product p ORDER BY p.price ASC";

        List<Product> products =
                session.createQuery(hql, Product.class).list();

        System.out.println("\nProducts Sorted by Price ASC");

        for (Product p : products) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }

    public static void sortProductsByPriceDescending(Session session) {

        String hql = "FROM Product p ORDER BY p.price DESC";

        List<Product> products =
                session.createQuery(hql, Product.class).list();

        System.out.println("\nProducts Sorted by Price DESC");

        for (Product p : products) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }

    public static void sortProductsByQuantityDescending(Session session) {

        String hql = "FROM Product p ORDER BY p.quantity DESC";

        List<Product> products =
                session.createQuery(hql, Product.class).list();

        System.out.println("\nProducts Sorted by Quantity");

        for (Product p : products) {
            System.out.println(p.getName() + " - Quantity: " + p.getQuantity());
        }
    }
}