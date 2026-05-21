package entities;

import javax.persistence.*;
import java.util.List;

@Entity
public class Document {

    @Id
    private String ISBN;

    private String title;
    private int copiesNbr;

    @Enumerated(EnumType.STRING)
    private DocumentCategory category;

    @OneToMany(mappedBy = "document")
    private List<Loan> loans;

    public Document() {}

    public String getISBN() { return ISBN; }
    public void setISBN(String ISBN) { this.ISBN = ISBN; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getCopiesNbr() { return copiesNbr; }
    public void setCopiesNbr(int copiesNbr) { this.copiesNbr = copiesNbr; }

    public DocumentCategory getCategory() { return category; }
    public void setCategory(DocumentCategory category) { this.category = category; }

    public List<Loan> getLoans() { return loans; }
    public void setLoans(List<Loan> loans) { this.loans = loans; }
}