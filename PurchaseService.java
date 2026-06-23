package org.car.services;

import java.util.Date;
import java.util.List;

import org.car.dao.Purchase;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Service;

@Service
public class PurchaseService implements ParentService {

    public PurchaseService() {
        System.out.println(getClass().getName() + " Object Created");
    }

    private Session getNewSession() {
        return new Configuration()
            .configure("/org/car/controller/hibernate.cfg.xml")
            .buildSessionFactory()
            .openSession();
    }

    public boolean addPurchase(int buyerId, int carId) {
        try {
            Session session = getNewSession();
            session.beginTransaction();
            Purchase purchase = new Purchase();
            purchase.setBuyerId(buyerId);
            purchase.setCarId(carId);
            purchase.setPurchaseDate(new Date());
            purchase.setCreated(new Date());
            purchase.setModified(new Date());
            session.save(purchase);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Purchase> getPurchasesByBuyer(int buyerId) {
        Session session = getNewSession();
        session.beginTransaction();
        List<Purchase> list = session.createQuery(
            "from Purchase where buyerId=" + buyerId).list();
        session.getTransaction().commit();
        return list;
    }
}