package sn.isi.microbank.controller;

import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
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
import java.io.OutputStream;
import java.util.List;

@WebServlet("/accounts/statement")
public class StatementServlet extends HttpServlet {

    private AccountDAO accountDAO = new AccountDAO();
    private OperationDAO operationDAO = new OperationDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long accountId = Long.parseLong(request.getParameter("id"));
        Account compte = accountDAO.findById(accountId);
        List<Operation> operations = operationDAO.findByAccount(accountId, 0, 1000);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=releve_" + compte.getNumeroCompte() + ".pdf");

        try {
            Document document = new Document();
            OutputStream out = response.getOutputStream();
            PdfWriter.getInstance(document, out);
            document.open();

            Font titreFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font normalFont = new Font(Font.HELVETICA, 11);
            Font boldFont = new Font(Font.HELVETICA, 11, Font.BOLD);

            document.add(new Paragraph("MICROBANK", titreFont));
            document.add(new Paragraph("Relevé de compte", boldFont));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Client : " + compte.getClient().getPrenom() + " " + compte.getClient().getNom(), normalFont));
            document.add(new Paragraph("Compte : " + compte.getNumeroCompte(), normalFont));
            document.add(new Paragraph("Type : " + compte.getType(), normalFont));
            document.add(new Paragraph("Date d'ouverture : " + compte.getDateOuverture(), normalFont));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);

            table.addCell(new PdfPCell(new Paragraph("Date", boldFont)));
            table.addCell(new PdfPCell(new Paragraph("Référence", boldFont)));
            table.addCell(new PdfPCell(new Paragraph("Type", boldFont)));
            table.addCell(new PdfPCell(new Paragraph("Montant", boldFont)));

            double totalDepots = 0;
            double totalRetraits = 0;

            for (Operation op : operations) {
                table.addCell(new PdfPCell(new Paragraph(op.getDateOperation().toString(), normalFont)));
                table.addCell(new PdfPCell(new Paragraph(op.getReference(), normalFont)));
                table.addCell(new PdfPCell(new Paragraph(op.getType(), normalFont)));
                table.addCell(new PdfPCell(new Paragraph(op.getMontant() + " FCFA", normalFont)));

                if ("DEPOT".equals(op.getType())) {
                    totalDepots += op.getMontant();
                } else if ("RETRAIT".equals(op.getType())) {
                    totalRetraits += op.getMontant();
                }
            }

            document.add(table);
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Total des dépôts : " + totalDepots + " FCFA", normalFont));
            document.add(new Paragraph("Total des retraits : " + totalRetraits + " FCFA", normalFont));
            document.add(new Paragraph("Solde final : " + compte.getSolde() + " FCFA", boldFont));

            document.close();

        } catch (Exception e) {
            throw new ServletException("Erreur lors de la génération du PDF", e);
        }
    }
}