package com.procurepulse.dao;

import org.hibernate.Session;
import com.procurepulse.entity.AuditLog;

import java.time.LocalDateTime;
import java.util.List;

public class AuditLogDao {

    public void save(Session session, AuditLog log) {
        session.persist(log);
    }

    public List<AuditLog> findByDateRange(Session session,
                                          LocalDateTime from,
                                          LocalDateTime to) {
        return session.createQuery(
                "from AuditLog a where a.atTime between :from and :to order by a.atTime desc",
                AuditLog.class)
                .setParameter("from", from)
                .setParameter("to", to)
                .getResultList();
    }
}
