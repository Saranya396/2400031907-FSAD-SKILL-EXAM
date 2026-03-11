package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

       
        Transport t1 = new Transport(5,"Saranya","23/2","Yes");
        Transport t2 = new Transport(6,"Chaitanya","25/3","No");

        session.save(t1);
        session.save(t2);

        tx.commit();

        // HQL Query (View all records)
        Query<Transport> query = session.createQuery("from Transport", Transport.class);

        List<Transport> list = query.list();

        for(Transport t : list)
        {
            System.out.println(t.getId()+" "+t.getName()+" "+t.getDate()+" "+t.getStatus());
        }

        session.close();
    }
}