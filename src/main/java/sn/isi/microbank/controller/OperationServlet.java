package sn.isi.microbank.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import sn.isi.microbank.dao.AccountDAO;
import sn.isi.microbank.dao.OperationDAO;
import sn.isi.microbank.model.Account;
import sn.isi.microbank.model.Operation;
import sn.isi.microbank.model.User;
import sn.isi.microbank.service.OperationService;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet({"/operations", "/operations/deposit", "/operations/withdraw", "/operations/transfer"})
public class OperationServlet extends HttpServlet {

    private OperationService operationService = new OperationService();
    private OperationDAO operationDAO = new OperationDAO();
    private AccountDAO accountDAO = new AccountDAO();
    private static final int TAILLE_PAGE = 10;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if (path.equals("/operations/deposit")) {
            afficherFormulaire(request, response, "deposit.jsp");
        } else if (path.equals("/operations/withdraw")) {
            afficherFormulaire(request, response, "withdraw.jsp");
        } else if (path.equals("/operations/transfer")) {
            afficherFormulaire(request, response, "transfer.jsp");
        } else {
            afficherHistorique(request, response);
        }
    }

    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response, String vue)
            throws ServletException, IOException {
        Long accountId = Long.parseLong(request.getParameter("accountId"));
        Account account = accountDAO.findById(accountId);
        request.setAttribute("compte", account);
        request.getRequestDispatcher("/WEB-INF/views/operations/" + vue).forward(request, response);
    }

    private void afficherHistorique(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accountIdParam = request.getParameter("accountId");
        if (accountIdParam == null || accountIdParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/accounts");
            return;
        }

        Long accountId = Long.parseLong(accountIdParam);
        Account account = accountDAO.findById(accountId);

        String pageParam = request.getParameter("page");
        int page = (pageParam != null) ? Integer.parseInt(pageParam) : 0;

        String type = request.getParameter("type");
        String du = request.getParameter("du");
        String au = request.getParameter("au");
        String montantMinParam = request.getParameter("montantMin");
        String montantMaxParam = request.getParameter("montantMax");

        LocalDateTime debut = (du != null && !du.isEmpty()) ? LocalDateTime.parse(du + "T00:00:00") : null;
        LocalDateTime fin = (au != null && !au.isEmpty()) ? LocalDateTime.parse(au + "T23:59:59") : null;
        Double montantMin = (montantMinParam != null && !montantMinParam.isEmpty()) ? Double.parseDouble(montantMinParam) : null;
        Double montantMax = (montantMaxParam != null && !montantMaxParam.isEmpty()) ? Double.parseDouble(montantMaxParam) : null;

        List<Operation> operations = operationDAO.filter(accountId, type, debut, fin, montantMin, montantMax, page, TAILLE_PAGE);
        long total = operationDAO.countByAccount(accountId);
        int totalPages = (int) Math.ceil((double) total / TAILLE_PAGE);

        request.setAttribute("compte", account);
        request.setAttribute("operations", operations);
        request.setAttribute("page", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("type", type);
        request.setAttribute("du", du);
        request.setAttribute("au", au);
        request.setAttribute("montantMin", montantMinParam);
        request.setAttribute("montantMax", montantMaxParam);

        request.getRequestDispatcher("/WEB-INF/views/operations/list.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        Long accountId = Long.parseLong(request.getParameter("accountId"));
        double montant = Double.parseDouble(request.getParameter("montant"));

        try {
            if (path.equals("/operations/deposit")) {
                operationService.deposit(accountId, montant, user.getId());
            } else if (path.equals("/operations/withdraw")) {
                operationService.withdraw(accountId, montant, user.getId());
            } else if (path.equals("/operations/transfer")) {
                String numeroDestination = request.getParameter("numeroCompteDestination");
                Account destination = accountDAO.findByNumeroCompte(numeroDestination);
                if (destination == null) {
                    throw new Exception("Compte destinataire introuvable");
                }
                operationService.transfer(accountId, destination.getId(), montant, user.getId());
            }
            response.sendRedirect(request.getContextPath() + "/accounts/details?id=" + accountId);
        } catch (Exception e) {
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("compte", accountDAO.findById(accountId));
            String vue = path.equals("/operations/deposit") ? "deposit.jsp"
                    : path.equals("/operations/withdraw") ? "withdraw.jsp" : "transfer.jsp";
            request.getRequestDispatcher("/WEB-INF/views/operations/" + vue).forward(request, response);
        }
    }
}