package com.procurepulse.dao;

import org.hibernate.Session;
import com.procurepulse.entity.Vendor;

import java.util.List;

public class VendorDao {

    public void save(Session session, Vendor vendor) {
        session.persist(vendor);
    }

    public Vendor findByVendorCode(Session session, String vendorCode) {
        return session.createQuery(
                "from Vendor v where v.vendorCode = :code",
                Vendor.class)
                .setParameter("code", vendorCode)
                .uniqueResult();
    }

    public List<Vendor> findActiveVendors(Session session) {
        return session.createQuery(
                "from Vendor v where v.status = 'ACTIVE' order by v.name",
                Vendor.class)
                .getResultList();
    }
}
