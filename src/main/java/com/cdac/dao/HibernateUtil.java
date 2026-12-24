package com.cdac.dao;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.cdac.model.Student;
import com.cdac.model.User;

public class HibernateUtil {

    private static SessionFactory factory;

    static {

        try {

            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Student.class)
                    .addAnnotatedClass(User.class)
                    .buildSessionFactory();

        } catch (Exception e) {

            e.printStackTrace();

            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getFactory() {

        return factory;
    }
}