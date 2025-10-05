package org.example.universitymanagementsystem.entities;

import jakarta.persistence.*;
import org.example.universitymanagementsystem.models.Level;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "course", schema = "public")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "course_id")
    private Long id;

    @Column(name = "course_name", nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private Level level;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professor_id")
    private Professor professor;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "courses")
    private List<Enrollment>enrollements;

    public Course() {
    }

    public Course(String name, Level level) {
        this.name = name;
        this.level = level;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        professor.setCourses(List.of(this));
        this.professor = professor;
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
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", level=" + level +
                '}';
    }
}
