package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Vehicle.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Record
        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("Electric Vehicle");
        v.setStatus("Available");
        v.setDate(new Date());

        session.persist(v);

        // Update Record using ID
        Vehicle vehicle = session.find(Vehicle.class, 1);

        if(vehicle != null)
        {
            vehicle.setName("Updated Car");
            vehicle.setStatus("Booked");
        }

        tx.commit();

        session.close();
        sf.close();

        System.out.println("Operations Completed Successfully");
    }
}