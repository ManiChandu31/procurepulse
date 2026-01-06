package com.procurepulse.dao;

import org.hibernate.Session;
import com.procurepulse.entity.Payment;

import java.math.BigDecimal;

public class PaymentDao {

    public void save(Session session, Payment payment) {
        session.persist(payment);
    }

    public BigDecimal totalPaidForInvoice(Session session, Long invoiceId) {
        return session.createQuery(
                "select coalesce(sum(p.paidAmount),0) from Payment p where p.invoice.id = :id",
                BigDecimal.class)
                .setParameter("id", invoiceId)
                .uniqueResult();
    }
}
