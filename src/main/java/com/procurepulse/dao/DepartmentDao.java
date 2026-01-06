package com.procurepulse.dao;

import org.hibernate.Session;
import com.procurepulse.entity.Department;

public class DepartmentDao {

    public void save(Session session, Department department) {
        session.persist(department);
    }

    public Department findByDeptCode(Session session, String deptCode) {
        return session.createQuery(
                "from Department d where d.deptCode = :code",
                Department.class)
                .setParameter("code", deptCode)
                .uniqueResult();
    }
}
