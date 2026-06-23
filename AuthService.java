package org.car.services;

import java.util.List;

import org.car.dao.User;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements ParentService {

    public AuthService() {
        System.out.println(getClass().getName() + " Object Created");
    }

    private Session getNewSession() {
        return new Configuration()
            .configure("/org/car/controller/hibernate.cfg.xml")
            .buildSessionFactory()
            .openSession();
    }

    public boolean register(String username, String password, String role) {
        try {
            Session session = getNewSession();
            session.beginTransaction();

            Query checkQuery = session.createQuery(
                "from User where username='" + username + "'"
            );
            List<User> existing = checkQuery.list();
            if (!existing.isEmpty()) {
                session.getTransaction().rollback();
                return false;
            }

            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setRole(role.toUpperCase());
            user.setStatus(1);
            user.setCreated(new java.util.Date());
            user.setModified(new java.util.Date());

            session.save(user);
            session.getTransaction().commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User getUserById(int id) {
        Session session = getNewSession();
        session.beginTransaction();
        Query query = session.createQuery(
            "from User where id=" + id + " and status=1"
        );
        List<User> list = query.list();
        session.getTransaction().commit();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }
}