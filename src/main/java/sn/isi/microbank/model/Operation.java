package sn.isi.microbank.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "operations")
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;

    private String type;

    private double montant;

    @Column(name = "date_operation")
    private LocalDateTime dateOperation;

    private String description;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(name = "compte_partenaire")
    private String comptePartenaire;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Operation() {
    }

    public Operation(String reference, String type, double montant, String description,
                     Account account, User user) {
        this.reference = reference;
        this.type = type;
        this.montant = montant;
        this.description = description;
        this.account = account;
        this.user = user;
        this.dateOperation = LocalDateTime.now();
    }

    // --- Getters / Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public LocalDateTime getDateOperation() {
        return dateOperation;
    }

    public void setDateOperation(LocalDateTime dateOperation) {
        this.dateOperation = dateOperation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public String getComptePartenaire() {
        return comptePartenaire;
    }

    public void setComptePartenaire(String comptePartenaire) {
        this.comptePartenaire = comptePartenaire;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}