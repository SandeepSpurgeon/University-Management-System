package org.example.universitymanagementsystem.repositories;

import org.example.universitymanagementsystem.entities.Enrollment;
import org.example.universitymanagementsystem.models.StudentCourseId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, StudentCourseId> {
}
