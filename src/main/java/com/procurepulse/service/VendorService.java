package com.procurepulse.service;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.procurepulse.config.HibernateUtil;
import com.procurepulse.entity.Vendor;

public class VendorService {

    public void createVendor(Vendor vendor) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(vendor);
            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Vendor getByVendorCode(String vendorCode) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "from Vendor v where v.vendorCode = :code",
                    Vendor.class)
                    .setParameter("code", vendorCode)
                    .uniqueResult();
        }
    }
}
