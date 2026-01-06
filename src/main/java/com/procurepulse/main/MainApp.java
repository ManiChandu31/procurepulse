package com.procurepulse.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.procurepulse.config.HibernateUtil;
import com.procurepulse.entity.Department;

import java.math.BigDecimal;

public class MainApp {

    public static void main(String[] args) {

        System.out.println("===== Hibernate ProcurePulse Test Start =====");

        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction tx = null;

        try {
            // Load SessionFactory
            sessionFactory = HibernateUtil.getSessionFactory();
            session = sessionFactory.openSession();
            tx = session.beginTransaction();

            // Test insert into departments table
            Department dept = new Department();
            dept.setDeptCode("IT");
            dept.setName("Information Technology");
            dept.setYearlyBudget(new BigDecimal("3000000.00"));

            session.persist(dept);

            tx.commit();
            System.out.println("Department inserted successfully.");

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();

        } finally {

            if (session != null) {
                session.close();
            }
            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }

        System.out.println("===== Hibernate ProcurePulse Test End =====");
    }
}
