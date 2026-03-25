package edu.cca.john.cse.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.cca.john.cse.dto.CourseDto;
import edu.cca.john.cse.exception.CourseNotFoundException;
import edu.cca.john.cse.mapper.CourseMapper;
import edu.cca.john.cse.model.Course;
import edu.cca.john.cse.repository.CourseRepository;
import edu.cca.john.cse.servicecontract.CourseService;

@Service
public class CourseServiceImpl implements CourseService {
	@Autowired private CourseRepository courseRepository;

	@Override public CourseDto createCourse(CourseDto courseDto) {
		/*Course course = CourseMapper.mapToCourse(courseDto);
		Course savedCourse = courseRepository.save(course);
		return CourseMapper.mapToCourseDto(savedCourse);*/
		return CourseMapper.mapToCourseDto(
				courseRepository.save(CourseMapper.mapToCourse(courseDto)));
	}
	@Override public List<CourseDto> readAllCourses() {
		List<Course> courses = courseRepository.findAll();
		List<CourseDto> coursesDto = new ArrayList<CourseDto>();
		for(Course course : courses) {
			coursesDto.add(CourseMapper.mapToCourseDto(course));
		}
		return coursesDto;
	}
	@Override public CourseDto readCourseById(Long courseId) {
		Course course = courseRepository
				.findById(courseId)
				.orElseThrow(
						() -> new CourseNotFoundException(
								"Course Not Found with Id " + courseId + "!"));
		return CourseMapper.mapToCourseDto(course);
	}
	@Override public CourseDto updateCourse(Long courseId, CourseDto courseDto) {
		Course course = courseRepository
				.findById(courseId)
				.orElseThrow(() -> new CourseNotFoundException(
						"Course Not Found with Id " + courseId + "!"));
		course.setCourseName(courseDto.getCourseName());
		course.setFeesAmount(courseDto.getFeesAmount());
		course.setHoursDuration(courseDto.getHoursDuration());
		Course updatedCourse = courseRepository.save(course);
		return CourseMapper.mapToCourseDto(updatedCourse);
	}
	@Override public String deleteCourse(Long courseId) {
		Course course = courseRepository
				.findById(courseId)
				.orElseThrow(() -> new CourseNotFoundException(
						"Course Not Found with Id " + courseId + "!"));
		courseRepository.delete(course);
		return "Course Id " + courseId + " Successfully Deleted";
	}
}
