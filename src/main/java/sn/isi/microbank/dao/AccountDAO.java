package sn.isi.microbank.dao;

import jakarta.persistence.EntityManager;
import sn.isi.microbank.model.Account;
import sn.isi.microbank.util.JPAUtil;

import java.util.List;

public class AccountDAO {

    public void save(Account account) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(account);
        em.getTransaction().commit();
        em.close();
    }

    public void update(Account account) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(account);
        em.getTransaction().commit();
        em.close();
    }

    public Account findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Account account = em.find(Account.class, id);
        em.close();
        return account;
    }

    public Account findByNumeroCompte(String numeroCompte) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Account> results = em.createQuery(
                        "SELECT a FROM Account a WHERE a.numeroCompte = :num", Account.class)
                .setParameter("num", numeroCompte)
                .getResultList();
        em.close();
        return results.isEmpty() ? null : results.get(0);
    }

    public List<Account> findByClient(Long clientId) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Account> comptes = em.createQuery(
                        "SELECT a FROM Account a WHERE a.client.id = :cid", Account.class)
                .setParameter("cid", clientId)
                .getResultList();
        em.close();
        return comptes;
    }

    public List<Account> findAll(int page, int size) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Account> comptes = em.createQuery("SELECT a FROM Account a", Account.class)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
        em.close();
        return comptes;
    }

    public long count() {
        EntityManager em = JPAUtil.getEntityManager();
        Long total = em.createQuery("SELECT COUNT(a) FROM Account a", Long.class).getSingleResult();
        em.close();
        return total;
    }
}