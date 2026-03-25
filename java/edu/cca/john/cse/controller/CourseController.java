package edu.cca.john.cse.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.cca.john.cse.dto.CourseDto;
import edu.cca.john.cse.servicecontract.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
	@Autowired private CourseService courseService;
	@PostMapping public ResponseEntity<CourseDto> createCourse(
			@RequestBody CourseDto courseDto){
		return new ResponseEntity<CourseDto>(
				courseService.createCourse(courseDto),HttpStatus.CREATED);
	}
	@GetMapping("/{courseId}") public ResponseEntity<CourseDto> readCourseById(
			@PathVariable Long courseId){
		return new ResponseEntity<CourseDto>(
				courseService.readCourseById(courseId),HttpStatus.OK);
	}
	@GetMapping public ResponseEntity<List<CourseDto>> readAllCourses(){
		return new ResponseEntity<List<CourseDto>>(
				courseService.readAllCourses(),HttpStatus.OK);
	}
	@PutMapping("/{courseId}") public ResponseEntity<CourseDto> updateCourse(
			@PathVariable Long courseId,@RequestBody CourseDto courseDto){
		return new ResponseEntity<CourseDto>(
				courseService.updateCourse(courseId, courseDto),HttpStatus.OK);
	}
	@DeleteMapping("/{courseId}") public ResponseEntity<String> deleteCourse(
			@PathVariable Long courseId){
		return new ResponseEntity<String>(
				courseService.deleteCourse(courseId),HttpStatus.OK);
	}
}


