package edu.cca.john.cse.mapper;

import edu.cca.john.cse.dto.CourseDto;
import edu.cca.john.cse.model.Course;

public class CourseMapper {
	public static Course mapToCourse(CourseDto courseDto) {
		return new Course(
				courseDto.getId(),
				courseDto.getCourseName(),
				courseDto.getHoursDuration(),
				courseDto.getFeesAmount()
				);
	}
	public static CourseDto mapToCourseDto(Course course) {
		return new CourseDto(
				course.getId(),
				course.getCourseName(),
				course.getHoursDuration(),
				course.getFeesAmount()
				);
	}

}
