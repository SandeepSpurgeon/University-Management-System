package org.example.universitymanagementsystem.entities;

import jakarta.persistence.*;
import org.example.universitymanagementsystem.models.ContactInfo;

import javax.print.attribute.standard.MediaSize;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "student", schema = "public", uniqueConstraints =
    @UniqueConstraint(name = "uniq_student_roll_no", columnNames = "roll_no")
, indexes =
    @Index(name = "idx_student_roll_no", columnList = "roll_no")
)
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "student_id")
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "roll_no", nullable = false)
    private String rollNo;

    @Column(name = "age")
    private int age;

    @Column(name = "email")
    private String email;

    @OneToMany(mappedBy = "students", fetch = FetchType.LAZY)
    private List<Enrollment> enrollements;

    @Transient
    private int dateOfBirth;

    @Embedded
    private ContactInfo contactInfo;


    public Student() {
    }

    public Student(String fullName, String rollNo, int age, String email) {
        this.fullName = fullName;
        this.rollNo = rollNo;
        this.age = age;
        this.email = email;
        this.dateOfBirth = calculateDateOfBirth(age);
    }


    private int calculateDateOfBirth(int age) {
        return LocalDate.now().getYear() - age;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(int dateOfBirth) {
        this.dateOfBirth = calculateDateOfBirth(dateOfBirth);
    }

    public ContactInfo getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(ContactInfo contactInfo) {
        this.contactInfo = contactInfo;
    }

    public List<Enrollment> getEnrollements() {
        return enrollements;
    }

    public void setEnrollements(List<Enrollment> enrollements) {
        if(this.enrollements == null) {
            this.enrollements = new ArrayList<>();
        }

        this.enrollements.addAll(enrollements);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", rollNo='" + rollNo + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                '}';
    }
}
