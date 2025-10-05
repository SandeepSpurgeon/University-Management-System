package org.example.universitymanagementsystem.services;

import org.example.universitymanagementsystem.entities.Course;
import org.example.universitymanagementsystem.entities.Enrollment;
import org.example.universitymanagementsystem.entities.Enrollment;
import org.example.universitymanagementsystem.entities.Professor;
import org.example.universitymanagementsystem.entities.Student;
import org.example.universitymanagementsystem.models.ContactInfo;
import org.example.universitymanagementsystem.models.Level;
import org.example.universitymanagementsystem.models.StudentCourseId;
import org.example.universitymanagementsystem.repositories.CourseRepository;
import org.example.universitymanagementsystem.repositories.EnrollmentRepository;
import org.example.universitymanagementsystem.repositories.ProfessorRepository;
import org.example.universitymanagementsystem.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final ProfessorRepository professorRepository;
    private final EnrollmentRepository enrollmentRepository;

    private final Logger logger = Logger.getLogger(StudentService.class.getName());

    @Autowired
    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository, ProfessorRepository professorRepository, EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.professorRepository = professorRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Transactional(rollbackFor =  Exception.class)
    public void addStudent() {
        logger.info("Inside addStudent method");

        var zunaid = new Student("Zunaid Ahemad", "16121A05L4", 26,
                "zunaid.ahemad@gmail.com");
        zunaid.setContactInfo(new ContactInfo("9848032919"));
        var sandeep = new Student("Sandeep Valluru", "16121A05N7", 27,
                "sandeep.spurgeon@gmail.com");
        sandeep.setContactInfo(new ContactInfo("8374197789"));


        this.studentRepository.saveAll(List.of(zunaid, sandeep));
    }

    @Transactional(rollbackFor =  Exception.class)
    public void addCourseAndProfessor() {
        logger.info("Inside addCourse method");

        var java = new Course("Java", Level.Graduate);
        var python = new Course("Python", Level.Graduate);
        var ds = new Course("Ds", Level.PostGraduate);

        this.courseRepository.saveAll(List.of(java, python, ds));

        Professor shiva = this.professorRepository.findById(1L).get();
        java.setProfessor(shiva);

        Professor reddy =  this.professorRepository.findById(2L).get();
        python.setProfessor(reddy);
        ds.setProfessor(reddy);

    }

    @Transactional(readOnly = true)
    public void fetchProfessorAndCourse() {
        logger.info("Inside addCourseAndProfessor method");

        List<Course>  courses = this.courseRepository.findAll();

        for(Course course: courses){
            System.out.println("Course: " + course);
            System.out.println("Professor: " + course.getProfessor());
            System.out.println("Department: " + course.getProfessor().getDepartment());
        }
    }

    @Transactional(rollbackFor =  Exception.class)
    public void enrollment() {
        logger.info("Inside enrollment method");

        Course java = this.courseRepository.findById(1L).get();
        Course  python = this.courseRepository.findById(2L).get();
        Course ds =  this.courseRepository.findById(3L).get();

        Student zuanid = this.studentRepository.findById(1L).get();
        Student sandeep  = this.studentRepository.findById(2L).get();

        var enrollment1 = new Enrollment(new StudentCourseId(zuanid.getId(), java.getId()), LocalDateTime.now());
        var enrollment2 = new Enrollment(new StudentCourseId(zuanid.getId(), ds.getId()), LocalDateTime.now());
        var enrollment3 = new Enrollment(new StudentCourseId(sandeep.getId(), java.getId()), LocalDateTime.now());

        enrollment1.setStudents(zuanid);
        enrollment1.setCourses(java);

        enrollment2.setStudents(zuanid);
        enrollment2.setCourses(ds);

        enrollment3.setStudents(sandeep);
        enrollment3.setCourses(java);

        this.enrollmentRepository.saveAll(List.of(enrollment1, enrollment2, enrollment3));
    }

    @Transactional(readOnly = true)
    public void fetchEnrollments() {
        List<Enrollment> enrollments = this.enrollmentRepository.findAll();

        for(Enrollment enrollment: enrollments){
            System.out.println("Enrollment: " + enrollment);

            System.out.println("Students:" +  enrollment.getStudents());
            System.out.println("Courses:" +  enrollment.getCourses());
            System.out.println("Professor: " + enrollment.getCourses().getProfessor());
            System.out.println("Department: " + enrollment.getCourses().getProfessor().getDepartment());
        }
    }
}
