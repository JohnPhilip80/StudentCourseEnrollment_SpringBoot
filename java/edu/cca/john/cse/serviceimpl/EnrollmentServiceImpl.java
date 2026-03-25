package edu.cca.john.cse.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.cca.john.cse.dto.EnrollmentDto;
import edu.cca.john.cse.exception.CourseNotFoundException;
import edu.cca.john.cse.exception.EnrollmentNotFoundException;
import edu.cca.john.cse.exception.UserNotFoundException;
import edu.cca.john.cse.mapper.AppUserMapper;
import edu.cca.john.cse.mapper.CourseMapper;
import edu.cca.john.cse.mapper.EnrollmentMapper;
import edu.cca.john.cse.model.Enrollment;
import edu.cca.john.cse.repository.AppUserRepository;
import edu.cca.john.cse.repository.CourseRepository;
import edu.cca.john.cse.repository.EnrollmentRepository;
import edu.cca.john.cse.servicecontract.EnrollmentService;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {
	@Autowired private EnrollmentRepository enrlRepo;
	@Autowired private CourseRepository courseRepo;
	@Autowired private AppUserRepository appUserRepo;
	@Override
	public EnrollmentDto createEnrollment(EnrollmentDto enrollmentDto) {
		Long courseId = enrollmentDto.getCourse().getId();
		Long userId = enrollmentDto.getAppUser().getId();
		courseRepo.findById(courseId).orElseThrow(()-> new CourseNotFoundException("Course Not Found with Id " + courseId + "!"));
		appUserRepo.findById(userId).orElseThrow(() -> new UserNotFoundException("User Not Found with Id" + userId + "!"));
		return EnrollmentMapper.mapToEnrollmentDto(
				enrlRepo.save(EnrollmentMapper.mapToEnrollment(enrollmentDto)));
	}
	@Override
	public List<EnrollmentDto> readAllEnrollments() {
		List<Enrollment> enrollments = enrlRepo.findAll();
		List<EnrollmentDto> enrollmentsDto = new ArrayList<EnrollmentDto>();
		for(Enrollment enrollment:enrollments) {
			enrollmentsDto.add(EnrollmentMapper.mapToEnrollmentDto(enrollment));
		}
		return enrollmentsDto;
	}

	@Override
	public EnrollmentDto readEnrollmentById(Long enrollmentId) {
		Enrollment enrollment = enrlRepo
				.findById(enrollmentId)
				.orElseThrow(()-> new EnrollmentNotFoundException("Enrollment Not Found!"));
		return EnrollmentMapper.mapToEnrollmentDto(enrollment);
	}

	@Override
	public EnrollmentDto updateEnrollment(Long enrollmentId, EnrollmentDto enrollmentDto) {
		Enrollment enrollment = enrlRepo
				.findById(enrollmentId)
				.orElseThrow(()-> new EnrollmentNotFoundException("Enrollment Not Found!"));
		enrollment.setId(enrollmentDto.getId());
		enrollment.setAppUser(AppUserMapper.mapToAppUser(enrollmentDto.getAppUser()));
		enrollment.setCourse(CourseMapper.mapToCourse(enrollmentDto.getCourse()));
		Enrollment updatedEnrollment = enrlRepo.save(enrollment);
		return EnrollmentMapper.mapToEnrollmentDto(updatedEnrollment);
	}

	@Override
	public String deleteEnrollment(Long enrollmentId) {
		Enrollment enrollment = enrlRepo
				.findById(enrollmentId)
				.orElseThrow(()-> new EnrollmentNotFoundException("Enrollment Not Found!"));
		enrlRepo.delete(enrollment);
		return "Enrollment Deleted Successfully!";
	}
	@Override
	public List<EnrollmentDto> readUserEnrollments(Long userId) {
		List<Enrollment> enrollments = enrlRepo.findByAppUserId(userId);
		List<EnrollmentDto> enrollmentsDto = new ArrayList<EnrollmentDto>();
		for(Enrollment enrollment:enrollments) {
			enrollmentsDto.add(EnrollmentMapper.mapToEnrollmentDto(enrollment));
		}
		return enrollmentsDto;
	}
	@Override
	public List<EnrollmentDto> readCourseEnrollments(Long courseId) {
		List<Enrollment> enrollments = enrlRepo.findByCourseId(courseId);
		List<EnrollmentDto> enrollmentsDto = new ArrayList<EnrollmentDto>();
		for(Enrollment enrollment:enrollments) {
			enrollmentsDto.add(EnrollmentMapper.mapToEnrollmentDto(enrollment));
		}
		return enrollmentsDto;
	}

}
