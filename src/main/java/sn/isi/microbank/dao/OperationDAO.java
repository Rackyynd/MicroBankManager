package sn.isi.microbank.dao;

import jakarta.persistence.EntityManager;
import sn.isi.microbank.model.Operation;
import sn.isi.microbank.util.JPAUtil;

import java.time.LocalDateTime;
import java.util.List;

public class OperationDAO {

    public void save(Operation operation) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(operation);
        em.getTransaction().commit();
        em.close();
    }

    public Operation findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Operation operation = em.find(Operation.class, id);
        em.close();
        return operation;
    }

    public List<Operation> findByAccount(Long accountId, int page, int size) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Operation> operations = em.createQuery(
                        "SELECT o FROM Operation o WHERE o.account.id = :accId ORDER BY o.dateOperation DESC",
                        Operation.class)
                .setParameter("accId", accountId)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
        em.close();
        return operations;
    }

    public List<Operation> filter(Long accountId, String type, LocalDateTime debut, LocalDateTime fin,
                                  Double montantMin, Double montantMax, int page, int size) {
        EntityManager em = JPAUtil.getEntityManager();

        StringBuilder jpql = new StringBuilder("SELECT o FROM Operation o WHERE o.account.id = :accId");

        if (type != null && !type.isEmpty()) {
            jpql.append(" AND o.type = :type");
        }
        if (debut != null) {
            jpql.append(" AND o.dateOperation >= :debut");
        }
        if (fin != null) {
            jpql.append(" AND o.dateOperation <= :fin");
        }
        if (montantMin != null) {
            jpql.append(" AND o.montant >= :montantMin");
        }
        if (montantMax != null) {
            jpql.append(" AND o.montant <= :montantMax");
        }
        jpql.append(" ORDER BY o.dateOperation DESC");

        jakarta.persistence.TypedQuery<Operation> query = em.createQuery(jpql.toString(), Operation.class);
        query.setParameter("accId", accountId);
        if (type != null && !type.isEmpty()) {
            query.setParameter("type", type);
        }
        if (debut != null) {
            query.setParameter("debut", debut);
        }
        if (fin != null) {
            query.setParameter("fin", fin);
        }
        if (montantMin != null) {
            query.setParameter("montantMin", montantMin);
        }
        if (montantMax != null) {
            query.setParameter("montantMax", montantMax);
        }

        List<Operation> operations = query
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
        em.close();
        return operations;
    }

    public long countByAccount(Long accountId) {
        EntityManager em = JPAUtil.getEntityManager();
        Long total = em.createQuery(
                        "SELECT COUNT(o) FROM Operation o WHERE o.account.id = :accId", Long.class)
                .setParameter("accId", accountId)
                .getSingleResult();
        em.close();
        return total;
    }
}