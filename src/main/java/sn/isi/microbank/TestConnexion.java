package sn.isi.microbank;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TestConnexion {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("microbankPU");
        EntityManager em = emf.createEntityManager();

        System.out.println("Connexion réussie à la base de données !");

        em.close();
        emf.close();
    }
}