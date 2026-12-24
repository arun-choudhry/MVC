package com.cdac.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.cdac.model.Student;
import com.cdac.model.User;
@Repository
public class UserDAO {
	
	public boolean registerUser(User user, Student student) {
	    Session session = null;
	    Transaction transaction = null;
	    try {
	        session = HibernateUtil.getFactory().openSession();
	        transaction = session.beginTransaction();

	        user.setStudent(student);
	        student.setUser(user);

	        session.save(student);
	        session.save(user);

	        transaction.commit();
	        return true;
	    } catch (Exception e) {
	        e.printStackTrace(); 
	        if (transaction != null && transaction.isActive()) {
	            transaction.rollback();
	        }
	        return false;
	    } finally {
	        if (session != null && session.isOpen()) {
	            session.close();
	        }
	    }
	}

	public boolean updateUser(User user) {
		Transaction transaction=null;
		try(Session session = HibernateUtil.getFactory().openSession()) {
			transaction = session.beginTransaction();
			session.update(user);
			transaction.commit();
			return true;
		} catch (Throwable e) {
			if (transaction !=null) {
				transaction.rollback();
			}
			return false;
		}
	}
	public User loginUser(String username, String password) {
		try(Session session = HibernateUtil.getFactory().openSession()) {
			String hql="select u from User u left join fetch u.student where u.username = :username and u.password = :password";
			return session.createQuery(hql
                    ,
                    User.class)

                    .setParameter("username", username)
                    .setParameter("password", password)
                    .uniqueResult();
		} catch (Throwable e) {
			return null;
		}
	}
	public boolean exists(String username) {

        try (Session session =
                HibernateUtil.getFactory().openSession()) {

            Long count = session.createQuery(
                    "select count(u) from User u where u.username = :username",
                    Long.class)

                    .setParameter("username", username)
                    .uniqueResult();

            return count != null && count > 0;
        }
    }
}
