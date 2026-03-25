package edu.cca.john.cse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentDto {
	private Long id;
	private AppUserDto appUser;
	private CourseDto course;
}
