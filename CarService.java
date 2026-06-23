package org.car.services;

import java.util.Date;
import java.util.List;

import org.car.dao.Car;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Service;

@Service
public class CarService implements ParentService {

    public CarService() {
        System.out.println(getClass().getName() + " Object Created");
    }

    private Session getNewSession() {
        return new Configuration()
            .configure("/org/car/controller/hibernate.cfg.xml")
            .buildSessionFactory()
            .openSession();
    }

    public List<Car> getAllAvailableCars() {
        Session session = getNewSession();
        session.beginTransaction();
        List<Car> list = session.createQuery("from Car where status=0").list();
        session.getTransaction().commit();
        return list;
    }

    public Car getCarById(int carId) {
        Session session = getNewSession();
        session.beginTransaction();
        List<Car> list = session.createQuery("from Car where id=" + carId).list();
        session.getTransaction().commit();
        if (!list.isEmpty()) return list.get(0);
        return null;
    }

    public List<Car> getCarsBySeller(int sellerId) {
        Session session = getNewSession();
        session.beginTransaction();
        List<Car> list = session.createQuery("from Car where sellerId=" + sellerId).list();
        session.getTransaction().commit();
        return list;
    }

    public List<Car> getSoldCarsBySeller(int sellerId) {
        Session session = getNewSession();
        session.beginTransaction();
        List<Car> list = session.createQuery("from Car where sellerId=" + sellerId + " and status=1").list();
        session.getTransaction().commit();
        return list;
    }

    public boolean addCar(Car car) {
        try {
            Session session = getNewSession();
            session.beginTransaction();
            car.setStatus(0);
            car.setCreated(new Date());
            car.setModified(new Date());
            session.save(car);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateCar(Car updatedCar) {
        try {
            Session session = getNewSession();
            session.beginTransaction();
            Car existing = (Car) session.get(Car.class, updatedCar.getId());
            if (existing == null) {
                session.getTransaction().rollback();
                return false;
            }
            existing.setBrand(updatedCar.getBrand());
            existing.setModel(updatedCar.getModel());
            existing.setYear(updatedCar.getYear());
            existing.setColor(updatedCar.getColor());
            existing.setPrice(updatedCar.getPrice());
            existing.setDescription(updatedCar.getDescription());
            existing.setOwnershipHistory(updatedCar.getOwnershipHistory());
            existing.setModified(new Date());
            session.update(existing);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean markAsSold(int carId, int sellerId) {
        try {
            Session session = getNewSession();
            session.beginTransaction();
            Car car = (Car) session.get(Car.class, carId);
            if (car == null) {
                session.getTransaction().rollback();
                return false;
            }
            car.setStatus(1);
            car.setModified(new Date());
            session.update(car);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}