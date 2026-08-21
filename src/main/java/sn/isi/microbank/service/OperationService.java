package sn.isi.microbank.service;

import jakarta.persistence.EntityManager;
import sn.isi.microbank.model.Account;
import sn.isi.microbank.model.Operation;
import sn.isi.microbank.model.User;
import sn.isi.microbank.util.JPAUtil;

import java.time.LocalDateTime;

public class OperationService {

    public void deposit(Long accountId, double montant, Long userId) throws Exception {
        if (montant <= 0) {
            throw new Exception("Le montant doit être positif");
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            Account account = em.find(Account.class, accountId);
            if (account == null || !"ACTIF".equals(account.getStatut())) {
                throw new Exception("Compte introuvable ou inactif");
            }

            account.setSolde(account.getSolde() + montant);
            em.merge(account);

            User user = em.find(User.class, userId);
            Operation operation = new Operation(genererReference(), "DEPOT", montant,
                    "Dépôt sur le compte " + account.getNumeroCompte(), account, user);
            em.persist(operation);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void withdraw(Long accountId, double montant, Long userId) throws Exception {
        if (montant <= 0) {
            throw new Exception("Le montant doit être positif");
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            Account account = em.find(Account.class, accountId);
            if (account == null || !"ACTIF".equals(account.getStatut())) {
                throw new Exception("Compte introuvable ou inactif");
            }
            if (account.getSolde() < montant) {
                throw new Exception("Solde insuffisant");
            }

            account.setSolde(account.getSolde() - montant);
            em.merge(account);

            User user = em.find(User.class, userId);
            Operation operation = new Operation(genererReference(), "RETRAIT", montant,
                    "Retrait sur le compte " + account.getNumeroCompte(), account, user);
            em.persist(operation);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void transfer(Long accountFromId, Long accountToId, double montant, Long userId) throws Exception {
        if (montant <= 0) {
            throw new Exception("Le montant doit être positif");
        }
        if (accountFromId.equals(accountToId)) {
            throw new Exception("Les comptes source et destination doivent être différents");
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            Account source = em.find(Account.class, accountFromId);
            Account destination = em.find(Account.class, accountToId);

            if (source == null || destination == null) {
                throw new Exception("Compte source ou destination introuvable");
            }
            if (!"ACTIF".equals(source.getStatut()) || !"ACTIF".equals(destination.getStatut())) {
                throw new Exception("Les deux comptes doivent être actifs");
            }
            if (source.getSolde() < montant) {
                throw new Exception("Solde insuffisant sur le compte source");
            }

            source.setSolde(source.getSolde() - montant);
            destination.setSolde(destination.getSolde() + montant);
            em.merge(source);
            em.merge(destination);

            User user = em.find(User.class, userId);
            String reference = genererReference();

            Operation opDebit = new Operation(reference + "-D", "VIREMENT", montant,
                    "Virement vers " + destination.getNumeroCompte(), source, user);
            opDebit.setComptePartenaire(destination.getNumeroCompte());
            em.persist(opDebit);

            Operation opCredit = new Operation(reference + "-C", "VIREMENT", montant,
                    "Virement reçu de " + source.getNumeroCompte(), destination, user);
            opCredit.setComptePartenaire(source.getNumeroCompte());
            em.persist(opCredit);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    private String genererReference() {
        return "OP" + LocalDateTime.now().toString().replaceAll("[^0-9]", "");
    }
}