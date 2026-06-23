package org.car.services;

import java.util.List;

import org.car.dao.Car;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Service;

@Service
public class SellerService implements ParentService {

    public SellerService() {
        System.out.println(getClass().getName() + " Object Created");
    }

    private Session getNewSession() {
        return new Configuration()
            .configure("/org/car/controller/hibernate.cfg.xml")
            .buildSessionFactory()
            .openSession();
    }

    public List<Car> viewAllAvailableCars() {
        Session session = getNewSession();
        session.beginTransaction();
        Query query = session.createQuery("from Car where status=0");
        List<Car> list = query.list();
        session.getTransaction().commit();
        return list;
    }

    public List<Car> viewSoldCars(int sellerId) {
        Session session = getNewSession();
        session.beginTransaction();
        Query query = session.createQuery(
            "from Car where sellerId=" + sellerId + " and status=1"
        );
        List<Car> list = query.list();
        session.getTransaction().commit();
        return list;
    }
}