package org.example.universitymanagementsystem.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "department", schema = "public", uniqueConstraints =
    @UniqueConstraint(name = "uniq_department_name", columnNames = "department_name")
)
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_seq_dept")
    @SequenceGenerator(name = "gen_seq_dept", initialValue = 1, allocationSize = 1)
    @Column(name = "department_id")
    private Long id;

    @Column(name = "department_name", length = 100, nullable = false)
    private String departmentName;

    @OneToMany(mappedBy = "department")
    private List<Professor> professors;

    public Department() {
    }

    public Department(String departmentName) {
        this.departmentName = departmentName;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public List<Professor> getProfessors() {
        return professors;
    }

    public void setProfessors(List<Professor> professors) {
        if(this.professors == null) {
            this.professors = new ArrayList<>();
        }

        this.professors.addAll(professors);
    }


    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", departmentName='" + departmentName + '\'' +
                '}';
    }
}
