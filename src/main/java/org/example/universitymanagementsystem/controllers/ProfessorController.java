package org.example.universitymanagementsystem.controllers;

import org.example.universitymanagementsystem.services.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.function.support.RouterFunctionMapping;

import java.util.logging.Logger;

@RestController
public class ProfessorController {

    private final ProfessorService professorService;

    private final Logger looger = Logger.getLogger(ProfessorService.class.getName());

    @Autowired
    public ProfessorController(ProfessorService professorService, RouterFunctionMapping routerFunctionMapping) {
        this.professorService = professorService;
    }

    @GetMapping("/data")
    public void run() {
        looger.info("Inside Run method");

        professorService.addDepartment();
        professorService.addProfessorAndDepartment();
        professorService.fetchProfessorAndDepartment();

    }

}
