package com.procurepulse.service;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.procurepulse.config.HibernateUtil;
import com.procurepulse.entity.Employee;

public class EmployeeService {

    public void createEmployee(Employee emp) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(emp);
            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Employee getByEmpCode(String empCode) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "from Employee e where e.empCode = :code",
                    Employee.class)
                    .setParameter("code", empCode)
                    .uniqueResult();
        }
    }
}
