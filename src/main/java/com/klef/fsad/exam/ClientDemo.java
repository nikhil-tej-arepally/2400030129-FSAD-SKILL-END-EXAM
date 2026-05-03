package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Movie m1 = new Movie(1, "Inception", "2010", "Released");
        
        session.save(m1);

        System.out.println("Movie Inserted Successfully");

        Query q = session.createQuery(
            "update Movie set name=?1, status=?2 where id=?3"
        );

        q.setParameter(1, "Inception Updated");
        q.setParameter(2, "Re-Released");
        q.setParameter(3, 1);

        int rows = q.executeUpdate();

        System.out.println("Rows Updated: " + rows);

        tx.commit();

        session.close();
        sf.close();
    }
}