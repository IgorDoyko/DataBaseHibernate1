package dao;

import model.User;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import util.Util;

import java.util.List;

public class UserDaoHibernateImpl implements UserDao {

    private final Util util = new Util();

    public UserDaoHibernateImpl() {
    }

    @Override
    public void createUsersTable() {

        String sql = "CREATE TABLE IF NOT EXISTS users (" +
                "id BIGSERIAL PRIMARY KEY, " +
                "name VARCHAR(20) NOT NULL, " +
                "lastName VARCHAR(20) NOT NULL, " +
                "age SMALLINT NOT NULL" +
                ")";

        try (SessionFactory sessionFactory = util.getSessionFactory();
             Session session = sessionFactory.openSession()) {

            session.beginTransaction();
            session.createSQLQuery(sql).executeUpdate();
            session.getTransaction().commit();

        } catch (Exception e) {
            throw new RuntimeException("Таблица не создана" + e.getMessage());
        }
    }

    @Override
    public void dropUsersTable() {

        try (SessionFactory sessionFactory = util.getSessionFactory();
             Session session = sessionFactory.openSession()) {

            session.beginTransaction();
            session.createSQLQuery("DROP TABLE IF EXISTS users").executeUpdate();
            session.getTransaction().commit();

        } catch (Exception e) {
            throw new RuntimeException("Таблица не удалена" + e.getMessage());
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {

        try (SessionFactory sessionFactory = util.getSessionFactory();
             Session session = sessionFactory.openSession()) {

            session.beginTransaction();
            session.save(new User(name, lastName, age));
            session.getTransaction().commit();

        } catch (HibernateException e) {
            throw new RuntimeException("Пользователь не добавлен" + e.getMessage());
        }
    }

    @Override
    public void removeUserById(long id) {

        try (SessionFactory sessionFactory = util.getSessionFactory();
             Session session = sessionFactory.openSession()) {

            User user = session.createQuery("SELECT s FROM User s WHERE s.id = :id", User.class).setParameter("id", id).getSingleResult();

            session.beginTransaction();
            session.delete(user);
            session.getTransaction().commit();

        } catch (HibernateException e) {
            throw new RuntimeException("Пользователь не удален" + e.getMessage());
        }
    }

    @Override
    public List<User> getAllUsers() {

        try (SessionFactory sessionFactory = util.getSessionFactory();
             Session session = sessionFactory.openSession()) {

            return session.createQuery("SELECT s FROM User s", User.class).getResultList();
        } catch (HibernateException e) {
            throw new RuntimeException("Пользователи не получены" + e.getMessage());
        }
    }

    @Override
    public void cleanUsersTable() {

        try (SessionFactory sessionFactory = util.getSessionFactory();
             Session session = sessionFactory.openSession()) {

            session.beginTransaction();
            session.createQuery("DELETE FROM User s").executeUpdate();
            session.getTransaction().commit();

        } catch (HibernateException e) {
            throw new RuntimeException("Таблица не очищена" + e.getMessage());
        }
    }
}