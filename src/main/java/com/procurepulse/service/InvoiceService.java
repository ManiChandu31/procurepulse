package com.procurepulse.service;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.procurepulse.config.HibernateUtil;
import com.procurepulse.entity.Invoice;

public class InvoiceService {

    public void createInvoiceDraft(Invoice invoice) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(invoice);
            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Invoice getByInvoiceNo(String invoiceNo) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "from Invoice i where i.invoiceNo = :invNo",
                    Invoice.class)
                    .setParameter("invNo", invoiceNo)
                    .uniqueResult();
        }
    }

    public void submitInvoice(String invoiceNo) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Invoice inv = session.createQuery(
                    "from Invoice i where i.invoiceNo = :invNo",
                    Invoice.class)
                    .setParameter("invNo", invoiceNo)
                    .uniqueResult();

            if (inv != null && "DRAFT".equals(inv.getStatus())) {
                inv.setStatus("SUBMITTED");
            }

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
