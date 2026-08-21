package sn.isi.microbank.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.isi.microbank.dao.ClientDAO;
import sn.isi.microbank.model.Client;

import java.time.LocalDate;
import java.io.IOException;
import java.util.List;

@WebServlet({"/clients", "/clients/details", "/clients/edit", "/clients/form"})
public class ClientServlet extends HttpServlet {

    private ClientDAO clientDAO = new ClientDAO();
    private static final int TAILLE_PAGE = 10;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if (path.equals("/clients/details")) {
            afficherDetails(request, response);
        } else if (path.equals("/clients/edit")) {
            afficherFormulaireEdition(request, response);
        } else if (path.equals("/clients/form")) {
            request.getRequestDispatcher("/WEB-INF/views/clients/form.jsp").forward(request, response);
        } else {
            afficherListe(request, response);
        }
    }

    private void afficherListe(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pageParam = request.getParameter("page");
        int page = (pageParam != null) ? Integer.parseInt(pageParam) : 0;

        String search = request.getParameter("search");

        List<Client> clients;
        long total;

        if (search != null && !search.isEmpty()) {
            clients = clientDAO.search(search, page, TAILLE_PAGE);
            total = clientDAO.count();
        } else {
            clients = clientDAO.findAll(page, TAILLE_PAGE);
            total = clientDAO.count();
        }

        int totalPages = (int) Math.ceil((double) total / TAILLE_PAGE);

        request.setAttribute("clients", clients);
        request.setAttribute("page", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("search", search);

        request.getRequestDispatcher("/WEB-INF/views/clients/list.jsp").forward(request, response);
    }

    private void afficherDetails(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Client client = clientDAO.findByIdWithComptes(id);
        request.setAttribute("client", client);
        request.getRequestDispatcher("/WEB-INF/views/clients/details.jsp").forward(request, response);
    }

    private void afficherFormulaireEdition(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Client client = clientDAO.findById(id);
        request.setAttribute("client", client);
        request.getRequestDispatcher("/WEB-INF/views/clients/form.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("create".equals(action)) {
            Client client = new Client(
                    request.getParameter("nom"),
                    request.getParameter("prenom"),
                    LocalDate.parse(request.getParameter("dateNaissance")),
                    request.getParameter("telephone"),
                    request.getParameter("email"),
                    request.getParameter("adresse"),
                    request.getParameter("numeroPiece")
            );
            clientDAO.save(client);
        } else if ("update".equals(action)) {
            Long id = Long.parseLong(request.getParameter("id"));
            Client client = clientDAO.findById(id);
            client.setNom(request.getParameter("nom"));
            client.setPrenom(request.getParameter("prenom"));
            client.setDateNaissance(LocalDate.parse(request.getParameter("dateNaissance")));
            client.setTelephone(request.getParameter("telephone"));
            client.setEmail(request.getParameter("email"));
            client.setAdresse(request.getParameter("adresse"));
            client.setNumeroPiece(request.getParameter("numeroPiece"));
            clientDAO.update(client);
        } else if ("delete".equals(action)) {
            Long id = Long.parseLong(request.getParameter("id"));
            clientDAO.delete(id);
        }

        response.sendRedirect(request.getContextPath() + "/clients");
    }
}