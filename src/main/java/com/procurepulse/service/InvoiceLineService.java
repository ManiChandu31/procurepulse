package com.procurepulse.service;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.procurepulse.config.HibernateUtil;
import com.procurepulse.entity.InvoiceLine;

public class InvoiceLineService {

    /**
     * Add a single invoice line
     * (Used only if not using cascade from Invoice)
     */
    public void addInvoiceLine(InvoiceLine line) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(line);
            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    /**
     * Delete an invoice line by id
     */
    public void deleteInvoiceLine(Long lineId) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            InvoiceLine line = session.get(InvoiceLine.class, lineId);
            if (line != null) {
                session.remove(line);
            }

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
