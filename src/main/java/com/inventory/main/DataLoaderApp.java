package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.inventory.loader.ProductDataLoader;
import com.inventory.util.HibernateUtil;

public class DataLoaderApp {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // Insert sample products
        ProductDataLoader.loadSampleProducts(session);

        session.close();
        factory.close();
    }
}