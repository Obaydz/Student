package entities;

import javax.persistence.*;

@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String startDate;
    private String endDate;

    @ManyToOne
    @JoinColumn(name = "student_cin")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "document_isbn")
    private Document document;

    public Loan() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Document getDocument() { return document; }
    public void setDocument(Document document) { this.document = document; }
}