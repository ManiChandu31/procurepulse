package com.procurepulse.dao;

import org.hibernate.Session;
import com.procurepulse.entity.InvoiceLine;

public class InvoiceLineDao {

    public void save(Session session, InvoiceLine line) {
        session.persist(line);
    }

    public void delete(Session session, InvoiceLine line) {
        session.remove(line);
    }
}
