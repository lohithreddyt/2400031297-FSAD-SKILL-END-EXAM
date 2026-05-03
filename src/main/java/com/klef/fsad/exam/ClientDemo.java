package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = null;
        Transaction tx = null;

        // =============================
        // I. INSERT RECORDS
        // =============================
        session = factory.openSession();
        tx = session.beginTransaction();

        Shipment s1 = new Shipment("Electronics", new Date(), "Delivered");
        Shipment s2 = new Shipment("Clothes", new Date(), "Pending");

        session.save(s1);
        session.save(s2);

        tx.commit();
        session.close();

        System.out.println("Records Inserted...");

        // =============================
        // II. DELETE USING HQL
        // =============================
        session = factory.openSession();
        tx = session.beginTransaction();

        int deleteId = 1;

        Query query = session.createQuery("delete from Shipment where id = :sid");
        query.setParameter("sid", deleteId);

        int result = query.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Deleted Rows: " + result);

        // =============================
        // III. DISPLAY REMAINING DATA
        // =============================
        session = factory.openSession();

        Query<Shipment> q = session.createQuery("from Shipment", Shipment.class);
        List<Shipment> list = q.list();

        System.out.println("Remaining Records:");

        for(Shipment s : list)
        {
            System.out.println(
                s.getId() + " | " +
                s.getName() + " | " +
                s.getDate() + " | " +
                s.getStatus()
            );
        }

        session.close();

        // Close factory
        factory.close();
    }
}