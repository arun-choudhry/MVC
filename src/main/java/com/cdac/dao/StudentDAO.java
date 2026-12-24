package com.cdac.dao;
import java.util.List;


import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.cdac.model.Student;

@Repository
public class StudentDAO {
	

	public Student getStudentById(int sid) {
		try(Session session=HibernateUtil.getFactory().openSession()) {
			return session.get(Student.class, sid);
			
		} catch (Exception e) {
			return null;
		}
	}
	
	public List<Student> getAllStudents() {
		try(Session session=HibernateUtil.getFactory().openSession()) {
			return session.createQuery("from Student", Student.class).list(); 
		} catch (Exception e) {
			return null;
		}
	}
	
	public boolean exists(int sid) {
		try(Session session=HibernateUtil.getFactory().openSession()){
			return session.get(Student.class, sid)!=null;
		} catch (Exception e) {
			return  false;
		}
		
	}

	public boolean deleteStudent(int sid) {
		Transaction transaction=null;
		try(Session session=HibernateUtil.getFactory().openSession()) {
			transaction=session.beginTransaction();
			Student student = session.get(Student.class, sid);

            if (student == null) {
                transaction.rollback();
                return false;
            }

			session.delete(sid);
			transaction.commit();
			return true;
		} catch (Exception e) {
			if (transaction!=null) {
				transaction.rollback();
			}	
			return false;
		}
	}
	public boolean updateStudent(Student student) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getFactory().openSession()) {

            transaction = session.beginTransaction();

            session.update(student);

            transaction.commit();

            return true;

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;
        }
    }
}
