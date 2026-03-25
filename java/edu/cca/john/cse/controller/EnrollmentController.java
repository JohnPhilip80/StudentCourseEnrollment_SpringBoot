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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.cca.john.cse.dto.EnrollmentDto;
import edu.cca.john.cse.servicecontract.EnrollmentService;


@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
	@Autowired private EnrollmentService enrlService;
	@PostMapping public ResponseEntity<EnrollmentDto> createEnrollment(
			@RequestBody EnrollmentDto enrollmentDto){
		return new ResponseEntity<EnrollmentDto>(
				enrlService.createEnrollment(enrollmentDto),HttpStatus.CREATED);
	}
	@GetMapping("/{enrollmentId}") public ResponseEntity<EnrollmentDto> readEnrollmentById(
			@PathVariable Long enrollmentId){
		return new ResponseEntity<EnrollmentDto>(
				enrlService.readEnrollmentById(enrollmentId),HttpStatus.OK);
	}
	@GetMapping public ResponseEntity<List<EnrollmentDto>> readAllEnrollments(){
		return new ResponseEntity<List<EnrollmentDto>>(
				enrlService.readAllEnrollments(),HttpStatus.OK);
	}
	@GetMapping("/user") public ResponseEntity<List<EnrollmentDto>> readUserEnrollments(
			@RequestParam(value="id") Long id){
		return new ResponseEntity<List<EnrollmentDto>>(
				enrlService.readUserEnrollments(id),HttpStatus.OK);
	}
	@GetMapping("/course") public ResponseEntity<List<EnrollmentDto>> readCourseEnrollments(
			@RequestParam(value="id") Long id){
		return new ResponseEntity<List<EnrollmentDto>>(
				enrlService.readCourseEnrollments(id),HttpStatus.OK);
	}
	@PutMapping("/{enrollmentId}") public ResponseEntity<EnrollmentDto> updateEnrollment(
			@PathVariable Long enrollmentId,@RequestBody EnrollmentDto enrollmentDto){
		return new ResponseEntity<EnrollmentDto>(
				enrlService.updateEnrollment(enrollmentId, enrollmentDto),HttpStatus.OK);
	}
	@DeleteMapping("/{enrollmentId}") public ResponseEntity<String> deleteEnrollment(
			@PathVariable Long enrollmentId){
		return new ResponseEntity<String>(
				enrlService.deleteEnrollment(enrollmentId),HttpStatus.OK);
	}
}
