package org.example.universitymanagementsystem.services;

import org.example.universitymanagementsystem.entities.Department;
import org.example.universitymanagementsystem.entities.Professor;
import org.example.universitymanagementsystem.repositories.DepartmentRepository;
import org.example.universitymanagementsystem.repositories.ProfessorRepository;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import java.util.logging.Logger;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final DepartmentRepository departmentRepository;

    private final Logger logger = Logger.getLogger(ProfessorService.class.getName());

    @Autowired
    public ProfessorService(ProfessorRepository professorRepository, DepartmentRepository departmentRepository) {
        this.professorRepository = professorRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional(noRollbackFor = Exception.class)
    public void addDepartment() {
        logger.info("Inside addDepartment method");

        var cse = new Department("CSE");
        var ece = new Department("ECE");
        var eee = new Department("EEE");
        var civil = new Department("Civil");

        this.departmentRepository.saveAll(List.of(cse, ece, eee, civil));
    }

    @Transactional(noRollbackFor = Exception.class)
    public void addProfessorAndDepartment() {

        logger.info("Inside addProfessorAndDepartment method");

        Department department = this.departmentRepository.findByDepartmentName("CSE");
        var shiva = new Professor("Shiva");
        shiva.setDepartment(department);

        this.professorRepository.save(shiva);

        var reddy = new Professor("Reddy");
        reddy.setDepartment(department);

        this.professorRepository.save(reddy);

    }

    @Transactional(readOnly = true)
    public void fetchProfessorAndDepartment() {
        logger.info("Inside fetchProfessorAndDepartment method");

       List<Professor> professors = this.professorRepository.findAll();

        for(Professor professor : professors) {
            System.out.println("Professor: " + professor);
            System.out.println("Department: " + professor.getDepartment());
        }

/*        List<Department> departments = this.departmentRepository.findAll();

        for(Department department : departments) {
            System.out.println("Department" + department);
            System.out.println("Professor" + department.getProfessors());
        } */
    }
}
