package sn.isi.microbank.dao;

import jakarta.persistence.EntityManager;
import sn.isi.microbank.model.User;
import sn.isi.microbank.util.JPAUtil;

import java.util.List;

public class UserDAO {

    public void save(User user) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(user);
        em.getTransaction().commit();
        em.close();
    }

    public void update(User user) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(user);
        em.getTransaction().commit();
        em.close();
    }

    public User findByLogin(String login) {
        EntityManager em = JPAUtil.getEntityManager();
        List<User> results = em.createQuery(
                        "SELECT u FROM User u WHERE u.login = :login", User.class)
                .setParameter("login", login)
                .getResultList();
        em.close();
        return results.isEmpty() ? null : results.get(0);
    }

    public User findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        User user = em.find(User.class, id);
        em.close();
        return user;
    }

    public List<User> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        List<User> users = em.createQuery("SELECT u FROM User u", User.class).getResultList();
        em.close();
        return users;
    }
}