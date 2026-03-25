package edu.cca.john.cse.servicecontract;

import java.util.List;
import edu.cca.john.cse.dto.EnrollmentDto;

public interface EnrollmentService {
	EnrollmentDto createEnrollment(EnrollmentDto enrollmentDto);
	List<EnrollmentDto> readAllEnrollments();
	EnrollmentDto readEnrollmentById(Long enrollmentId);
	EnrollmentDto updateEnrollment(Long enrollmentId,EnrollmentDto enrollmentDto);
	String deleteEnrollment(Long enrollmentId);
	List<EnrollmentDto> readUserEnrollments(Long userId);
	List<EnrollmentDto> readCourseEnrollments(Long courseId);
}
