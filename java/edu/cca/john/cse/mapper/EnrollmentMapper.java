package edu.cca.john.cse.mapper;

import edu.cca.john.cse.dto.EnrollmentDto;
import edu.cca.john.cse.model.Enrollment;

public class EnrollmentMapper {
	public static Enrollment mapToEnrollment(EnrollmentDto enrollmentDto) {
		return new Enrollment(
				enrollmentDto.getId(),
				AppUserMapper.mapToAppUser(enrollmentDto.getAppUser()),
				CourseMapper.mapToCourse(enrollmentDto.getCourse()));

	}
	public static EnrollmentDto mapToEnrollmentDto(Enrollment enrollment) {
		return new EnrollmentDto(
				enrollment.getId(),
				AppUserMapper.mapToAppUserDto(enrollment.getAppUser()),
				CourseMapper.mapToCourseDto(enrollment.getCourse())
				);
	}
}
