package sn.isi.microbank.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.isi.microbank.dao.AccountDAO;
import sn.isi.microbank.dao.ClientDAO;
import sn.isi.microbank.model.Account;
import sn.isi.microbank.model.Client;

import java.io.IOException;
import java.util.List;

@WebServlet({"/accounts", "/accounts/details", "/accounts/form"})
public class AccountServlet extends HttpServlet {

    private AccountDAO accountDAO = new AccountDAO();
    private ClientDAO clientDAO = new ClientDAO();
    private static final int TAILLE_PAGE = 10;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if (path.equals("/accounts/details")) {
            afficherDetails(request, response);
        } else if (path.equals("/accounts/form")) {
            afficherFormulaire(request, response);
        } else {
            afficherListe(request, response);
        }
    }

    private void afficherListe(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pageParam = request.getParameter("page");
        int page = (pageParam != null) ? Integer.parseInt(pageParam) : 0;

        List<Account> comptes = accountDAO.findAll(page, TAILLE_PAGE);
        long total = accountDAO.count();
        int totalPages = (int) Math.ceil((double) total / TAILLE_PAGE);

        request.setAttribute("comptes", comptes);
        request.setAttribute("page", page);
        request.setAttribute("totalPages", totalPages);

        request.getRequestDispatcher("/WEB-INF/views/accounts/list.jsp").forward(request, response);
    }

    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String clientId = request.getParameter("clientId");
        if (clientId != null) {
            Client client = clientDAO.findById(Long.parseLong(clientId));
            request.setAttribute("client", client);
        } else {
            request.setAttribute("clients", clientDAO.findAll(0, 1000));
        }

        request.getRequestDispatcher("/WEB-INF/views/accounts/form.jsp").forward(request, response);
    }

    private void afficherDetails(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Account compte = accountDAO.findById(id);
        request.setAttribute("compte", compte);
        request.getRequestDispatcher("/WEB-INF/views/accounts/details.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long clientId = Long.parseLong(request.getParameter("clientId"));
        String type = request.getParameter("type");
        double depotInitial = Double.parseDouble(request.getParameter("depotInitial"));

        Client client = clientDAO.findById(clientId);

        String numeroCompte = genererNumeroCompte();

        Account compte = new Account(numeroCompte, type, depotInitial, client);
        accountDAO.save(compte);

        response.sendRedirect(request.getContextPath() + "/clients/details?id=" + clientId);
    }

    private String genererNumeroCompte() {
        long timestamp = System.currentTimeMillis();
        return "CPT" + timestamp;
    }
}