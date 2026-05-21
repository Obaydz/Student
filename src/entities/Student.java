package entities;

import javax.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
public class Student {

    @Id
    private String CIN;
    private String name;
    private String surname;
    private String groupName;
    
    @OneToMany(mappedBy = "student")
    private List<Loan> loans;
    
    public Student(String c, String n, String s, String g) {
    	this.CIN = c;
    	this.name = n;
    	this.surname = s;
    	this.groupName = g;
    	this.loans = new ArrayList<Loan>();
    }

    public Student() {}

    public String getCIN() { return CIN; }
    public void setCIN(String CIN) { this.CIN = CIN; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }

    public List<Loan> getLoans() { return loans; }
    public void setLoans(List<Loan> loans) { this.loans = loans; }
}