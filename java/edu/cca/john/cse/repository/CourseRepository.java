package edu.cca.john.cse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.cca.john.cse.model.Course;

public interface CourseRepository extends JpaRepository<Course,Long> {
}
