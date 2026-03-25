package edu.cca.john.cse.mapper;

import edu.cca.john.cse.dto.AppRoleDto;
import edu.cca.john.cse.model.AppRole;

public class AppRoleMapper {
	public static AppRole mapToAppRole(AppRoleDto appRoleDto) {
		return new AppRole(
				appRoleDto.getId(),
				appRoleDto.getRoleName()
				);
	}
	public static AppRoleDto mapToAppRoleDto(AppRole appRole) {
		return new AppRoleDto(
				appRole.getId(),
				appRole.getRoleName()
				);
	}
}
