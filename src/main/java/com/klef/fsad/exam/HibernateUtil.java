package com.klef.fsad.exam;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil 
{
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() 
    {
        try 
        {
            return new Configuration()
                    .configure()
                    .addAnnotatedClass(Transport.class)
                    .buildSessionFactory();
        } 
        catch (Exception e) 
        {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() 
    {
        return sessionFactory;
    }
}