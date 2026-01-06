package com.procurepulse.service;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.procurepulse.config.HibernateUtil;
import com.procurepulse.entity.Department;

public class DepartmentService {

    public void createDepartment(Department department) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(department);
            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Department getByDeptCode(String deptCode) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "from Department d where d.deptCode = :code",
                    Department.class)
                    .setParameter("code", deptCode)
                    .uniqueResult();
        }
    }
}
