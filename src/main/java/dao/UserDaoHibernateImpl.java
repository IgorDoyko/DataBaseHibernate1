package dao;

import model.User;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import util.Util;

import java.util.ArrayList;
import java.util.List;

public class UserDaoHibernateImpl implements UserDao {

    private final Util util = new Util();

    public UserDaoHibernateImpl() {
    }

    @Override
    public void createUsersTable() {
        try {
            util.getConfiguration();

        } catch (Exception e) {
            throw new RuntimeException("Соединение с Hibernate не установлено" + e.getMessage());
        }
    }

    @Override
    public void dropUsersTable() {

    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        User user = new User(name, lastName, age);

        try {
            Configuration configuration = util.getConfiguration();
            SessionFactory sessionFactory = configuration.addAnnotatedClass(User.class).buildSessionFactory();
            Session session = sessionFactory.getCurrentSession();

            session.beginTransaction();
            session.save(user);
            session.getTransaction().commit();

        } catch (HibernateException e) {
            throw new RuntimeException("Пользователь не добавлен" + e.getMessage());
        }
    }

    @Override
    public void removeUserById(long id) {

        try {
            Configuration configuration = util.getConfiguration();
            SessionFactory sessionFactory = configuration.configure("hibernate.cfg.xml").buildSessionFactory();
            Session session = sessionFactory.openSession();

            session.beginTransaction();
            User user = (User) session.get(User.class, id);
            session.delete(user);
            session.getTransaction().commit();

        } catch (HibernateException e) {
            throw new RuntimeException("Пользователь не добавлен" + e.getMessage());
        }
    }

    @Override
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        try {
            Configuration configuration = util.getConfiguration();
            SessionFactory sessionFactory = configuration.configure("hibernate.cfg.xml").buildSessionFactory();
            Session session = sessionFactory.openSession();

            session.beginTransaction();
            list.add((User) session.get(User.class, 1L));
            list.add((User) session.get(User.class, 2L));
            list.add((User) session.get(User.class, 3L));
            list.add((User) session.get(User.class, 4L));
            session.getTransaction().commit();

            return list;
        } catch (HibernateException e) {
            throw new RuntimeException("Пользователь не добавлен" + e.getMessage());
        }
    }

    @Override
    public void cleanUsersTable() {

    }
}