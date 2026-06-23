package org.car.services;

import org.hibernate.cfg.Configuration;
import org.hibernate.classic.Session;

public interface ParentService {
    public static Session ses = getSession();

    public static Session getSession() {
        return new Configuration()
            .configure("/org/car/controller/hibernate.cfg.xml")
            .buildSessionFactory()
            .openSession();
    }
}