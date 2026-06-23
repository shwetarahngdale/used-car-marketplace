package org.car.services;

import java.util.List;

import org.car.dao.User;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Service;

@Service
public class LoginService implements ParentService {

    public LoginService() {
        System.out.println(getClass().getName() + " Object Created");
    }

    private Session getNewSession() {
        return new Configuration()
            .configure("/org/car/controller/hibernate.cfg.xml")
            .buildSessionFactory()
            .openSession();
    }

    public User getLogin(String username, String password) {
        Session session = getNewSession();
        session.beginTransaction();
        Query query = session.createQuery(
            "from User where status=1 and username='" + username +
            "' and password='" + password + "'"
        );
        List<User> userList = query.list();
        session.getTransaction().commit();
        if (!userList.isEmpty()) {
            return userList.get(0);
        }
        return null;
    }
}