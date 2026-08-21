package sn.isi.microbank.controller;

import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.isi.microbank.util.JPAUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        EntityManager em = JPAUtil.getEntityManager();

        Long nbClients = em.createQuery("SELECT COUNT(c) FROM Client c", Long.class).getSingleResult();
        Long nbComptes = em.createQuery("SELECT COUNT(a) FROM Account a", Long.class).getSingleResult();

        Double soldeTotal = em.createQuery("SELECT SUM(a.solde) FROM Account a", Double.class).getSingleResult();
        if (soldeTotal == null) {
            soldeTotal = 0.0;
        }

        LocalDateTime debutJour = LocalDate.now().atStartOfDay();
        LocalDateTime finJour = LocalDate.now().atTime(23, 59, 59);
        Long nbOperationsJour = em.createQuery(
                        "SELECT COUNT(o) FROM Operation o WHERE o.dateOperation BETWEEN :debut AND :fin", Long.class)
                .setParameter("debut", debutJour)
                .setParameter("fin", finJour)
                .getSingleResult();

        em.close();

        request.setAttribute("nbClients", nbClients);
        request.setAttribute("nbComptes", nbComptes);
        request.setAttribute("soldeTotal", soldeTotal);
        request.setAttribute("nbOperationsJour", nbOperationsJour);

        request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
    }
}