package com.procurepulse.dao;

import org.hibernate.Session;
import com.procurepulse.entity.Invoice;

import java.time.LocalDate;
import java.util.List;

public class InvoiceDao {

    public void save(Session session, Invoice invoice) {
        session.persist(invoice);
    }

    public Invoice findByInvoiceNo(Session session, String invoiceNo) {
        return session.createQuery(
                "from Invoice i where i.invoiceNo = :invNo",
                Invoice.class)
                .setParameter("invNo", invoiceNo)
                .uniqueResult();
    }

    public List<Invoice> findOverdueInvoices(Session session, LocalDate today) {
        return session.createQuery(
                "from Invoice i where i.dueDate < :today and i.status not in ('PAID','CANCELLED')",
                Invoice.class)
                .setParameter("today", today)
                .getResultList();
    }
}
