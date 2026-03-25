package edu.cca.john.cse.dto;

import java.util.HashSet;
import java.util.Set;
import edu.cca.john.cse.model.AppRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppUserDto {
	private Long id; 
	private String userName;
	private String emailId;
	private String password;
	private Set<AppRole> roles = new HashSet<>();
}
