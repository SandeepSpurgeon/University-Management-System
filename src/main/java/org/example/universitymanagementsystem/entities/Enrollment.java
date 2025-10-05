package org.example.universitymanagementsystem.entities;

import jakarta.persistence.*;
import org.example.universitymanagementsystem.models.StudentCourseId;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "enrollment", schema = "public")
public class Enrollment {


    @EmbeddedId
    @Column(name = "student_course_id")
    private StudentCourseId studentCourseId;

    @ManyToOne(fetch =  FetchType.LAZY)
    @MapsId(value = "student")
    private Student students;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId(value = "course")
    private Course courses;

    @CreationTimestamp
    private LocalDateTime enrolledOn;

    public Enrollment() {
    }

    public Enrollment(StudentCourseId studentCourseId, LocalDateTime enrolledOn) {
        this.studentCourseId = studentCourseId;
        this.enrolledOn = enrolledOn;
    }


    public StudentCourseId getStudentCourseId() {
        return studentCourseId;
    }

    public Student getStudents() {
        return students;
    }

    public void setStudents(Student students) {
        students.setEnrollements(List.of(this));
        this.students = students;
    }

    public Course getCourses() {
        return courses;
    }

    public void setCourses(Course courses) {
        courses.setEnrollements(List.of(this));
        this.courses = courses;
    }

    public LocalDateTime getEnrolledOn() {
        return enrolledOn;
    }

    public void setEnrolledOn(LocalDateTime enrolledOn) {
        this.enrolledOn = enrolledOn;
    }

    @Override
    public String toString() {
        return "Enrollement{" +
                "studentCourseId=" + studentCourseId +
                ", enrolledOn=" + enrolledOn +
                '}';
    }
}
