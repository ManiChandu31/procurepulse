package com.procurepulse.dao;

import org.hibernate.Session;
import com.procurepulse.entity.Employee;

public class EmployeeDao {

    public void save(Session session, Employee employee) {
        session.persist(employee);
    }

    public Employee findByEmpCode(Session session, String empCode) {
        return session.createQuery(
                "from Employee e where e.empCode = :code",
                Employee.class)
                .setParameter("code", empCode)
                .uniqueResult();
    }
}
