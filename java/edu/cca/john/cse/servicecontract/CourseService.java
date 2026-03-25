package edu.cca.john.cse.servicecontract;

import java.util.List;

import edu.cca.john.cse.dto.CourseDto;

public interface CourseService {
	CourseDto createCourse(CourseDto courseDto);
	List<CourseDto> readAllCourses();
	CourseDto readCourseById(Long courseId);
	CourseDto updateCourse(Long courseId,CourseDto courseDto);
	String deleteCourse(Long courseId);
}
