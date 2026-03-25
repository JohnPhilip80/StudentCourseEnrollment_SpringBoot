package edu.cca.john.cse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDto {
	private Long id;
	private String courseName;
	private String hoursDuration;
	private Double feesAmount;
}
