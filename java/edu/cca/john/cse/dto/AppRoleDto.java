package edu.cca.john.cse.dto;

import edu.cca.john.cse.model.EAppRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppRoleDto {
	private Long id;
	private EAppRole roleName;
}

