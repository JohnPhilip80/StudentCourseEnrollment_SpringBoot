package edu.cca.john.cse.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.cca.john.cse.model.Enrollment;
public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> {
	List<Enrollment> findByAppUserId(Long id);
	List<Enrollment> findByCourseId(Long id);
}
