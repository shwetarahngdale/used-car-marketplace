package org.car.services;

import java.util.List;

import org.car.dao.Car;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Service;

@Service
public class BuyerService implements ParentService {

    public BuyerService() {
        System.out.println(getClass().getName() + " Object Created");
    }

    private Session getNewSession() {
        return new Configuration()
            .configure("/org/car/controller/hibernate.cfg.xml")
            .buildSessionFactory()
            .openSession();
    }

    public List<Car> viewAvailableCars() {
        Session session = getNewSession();
        session.beginTransaction();
        Query query = session.createQuery("from Car where status=0");
        List<Car> list = query.list();
        session.getTransaction().commit();
        return list;
    }

    public Car viewCarDetails(int carId) {
        Session session = getNewSession();
        session.beginTransaction();
        Query query = session.createQuery("from Car where id=" + carId + " and status=0");
        List<Car> list = query.list();
        session.getTransaction().commit();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }
}