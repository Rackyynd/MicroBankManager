package sn.isi.microbank.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.isi.microbank.dao.AccountDAO;
import sn.isi.microbank.dao.OperationDAO;
import sn.isi.microbank.model.Account;
import sn.isi.microbank.model.Operation;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/operations/export")
public class ExportCsvServlet extends HttpServlet {

    private AccountDAO accountDAO = new AccountDAO();
    private OperationDAO operationDAO = new OperationDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long accountId = Long.parseLong(request.getParameter("accountId"));
        Account compte = accountDAO.findById(accountId);

        String type = request.getParameter("type");
        String du = request.getParameter("du");
        String au = request.getParameter("au");
        String montantMinParam = request.getParameter("montantMin");
        String montantMaxParam = request.getParameter("montantMax");

        LocalDateTime debut = (du != null && !du.isEmpty()) ? LocalDateTime.parse(du + "T00:00:00") : null;
        LocalDateTime fin = (au != null && !au.isEmpty()) ? LocalDateTime.parse(au + "T23:59:59") : null;
        Double montantMin = (montantMinParam != null && !montantMinParam.isEmpty()) ? Double.parseDouble(montantMinParam) : null;
        Double montantMax = (montantMaxParam != null && !montantMaxParam.isEmpty()) ? Double.parseDouble(montantMaxParam) : null;

        List<Operation> operations = operationDAO.filter(accountId, type, debut, fin, montantMin, montantMax, 0, 10000);

        response.setContentType("text/csv;charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=operations_" + compte.getNumeroCompte() + ".csv");

        PrintWriter writer = response.getWriter();
        writer.println("Date;Reference;Type;Montant;Description");

        for (Operation op : operations) {
            writer.println(op.getDateOperation() + ";" + op.getReference() + ";" + op.getType() + ";"
                    + op.getMontant() + ";" + op.getDescription());
        }

        writer.close();
    }
}