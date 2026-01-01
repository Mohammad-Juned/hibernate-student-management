package com.juned;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class StudentDAO {

    // ADD STUDENT
    public void addStudent(Student s) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(s);

        tx.commit();
        session.close();
    }

    // GET ALL STUDENTS
    public List<Student> getAllStudents() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Student> list =
                session.createQuery("from Student", Student.class).list();

        session.close();
        return list;
    }

    // GET STUDENT BY ROLL NO (MODERN METHOD)
    public Student getStudent(int rollNo) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Student s = session.find(Student.class, rollNo); // ✅ CURRENT

        session.close();
        return s;
    }

    // UPDATE STUDENT AGE
    public void updateStudentAge(int rollNo, int newAge) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = session.find(Student.class, rollNo); // ✅ CURRENT
        if (s != null) {
            s.setsAge(newAge);
        }

        tx.commit();
        session.close();
    }

    // DELETE ONE STUDENT
    public void deleteStudent(int rollNo) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = session.find(Student.class, rollNo); // ✅ CURRENT
        if (s != null) {
            session.remove(s);
        }

        tx.commit();
        session.close();
    }

    // DELETE ALL STUDENTS
    public int deleteAllStudents() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        int count = session
                .createQuery("delete from Student")
                .executeUpdate();

        tx.commit();
        session.close();
        return count;
    }
}
