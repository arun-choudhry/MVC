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
                    .setProperty("hibernate.connection.username", requiredEnv("DB_USERNAME"))
                    .setProperty("hibernate.connection.password", requiredEnv("DB_PASSWORD"))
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

    private static String requiredEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Required environment variable is not set: " + name);
        }
        return value;
    }
}