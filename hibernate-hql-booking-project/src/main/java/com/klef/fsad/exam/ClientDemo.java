package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Booking.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Booking b1 = new Booking();
        b1.setId(1);
        b1.setName("Vinay");
        b1.setDate("2026-03-12");
        b1.setStatus("Confirmed");

        Booking b2 = new Booking();
        b2.setId(2);
        b2.setName("Ravi");
        b2.setDate("2026-03-13");
        b2.setStatus("Pending");

        session.save(b1);
        session.save(b2);

        tx.commit();

        Query<Booking> q = session.createQuery("from Booking", Booking.class);
        List<Booking> list = q.getResultList();

        for(Booking b : list)
        {
            System.out.println(b.getId()+" "+b.getName()+" "+b.getDate()+" "+b.getStatus());
        }

        session.close();
        sf.close();
    }
}