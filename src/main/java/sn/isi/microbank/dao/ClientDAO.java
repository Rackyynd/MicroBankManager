package sn.isi.microbank.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import sn.isi.microbank.model.Client;
import sn.isi.microbank.util.JPAUtil;

import java.util.List;

public class ClientDAO {

    public void save(Client client) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(client);
        em.getTransaction().commit();
        em.close();
    }

    public void update(Client client) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(client);
        em.getTransaction().commit();
        em.close();
    }

    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        Client client = em.find(Client.class, id);
        if (client != null) {
            em.remove(client);
        }
        em.getTransaction().commit();
        em.close();
    }

    public Client findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Client client = em.find(Client.class, id);
        em.close();
        return client;
    }

    /**
     * Charge le client avec sa collection "comptes" déjà initialisée
     * (fetch join), pour éviter un LazyInitializationException dans les
     * vues qui affichent client.comptes après la fermeture de l'EntityManager
     * (ex: details.jsp).
     */
    public Client findByIdWithComptes(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String jpql = "SELECT c FROM Client c LEFT JOIN FETCH c.comptes WHERE c.id = :id";
            return em.createQuery(jpql, Client.class)
                    .setParameter("id", id)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public List<Client> findAll(int page, int size) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Client> clients = em.createQuery("SELECT c FROM Client c", Client.class)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
        em.close();
        return clients;
    }

    public List<Client> search(String keyword, int page, int size) {
        EntityManager em = JPAUtil.getEntityManager();
        String jpql = "SELECT c FROM Client c WHERE " +
                "c.nom LIKE :kw OR c.prenom LIKE :kw OR c.telephone LIKE :kw OR c.numeroPiece LIKE :kw";
        List<Client> clients = em.createQuery(jpql, Client.class)
                .setParameter("kw", "%" + keyword + "%")
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
        em.close();
        return clients;
    }

    public long count() {
        EntityManager em = JPAUtil.getEntityManager();
        Long total = em.createQuery("SELECT COUNT(c) FROM Client c", Long.class).getSingleResult();
        em.close();
        return total;
    }
}