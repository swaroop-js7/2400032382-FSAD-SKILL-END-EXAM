package com.klef.fsad.exam1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        session.beginTransaction();

        Department dept = new Department();
        dept.setName("CSE");
        dept.setDescription("Computer Science Department");
        dept.setCreatedDate(new Date());
        dept.setStatus("Active");

        session.save(dept);

        session.getTransaction().commit();
        System.out.println("Inserted Successfully");

        session.beginTransaction();

        int id = 1;
        Department d = session.get(Department.class, id);

        if(d != null)
        {
            session.delete(d);
            System.out.println("Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}