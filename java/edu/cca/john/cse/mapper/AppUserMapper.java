package edu.cca.john.cse.mapper;

import edu.cca.john.cse.dto.AppUserDto;
import edu.cca.john.cse.model.AppUser;

public class AppUserMapper {
	public static AppUser mapToAppUser(AppUserDto appUserDto) {
		return new AppUser(
				appUserDto.getId(),
				appUserDto.getUserName(),
				appUserDto.getEmailId(),
				appUserDto.getPassword(),
				appUserDto.getRoles()
				);
	}
	public static AppUserDto mapToAppUserDto(AppUser appUser) {
		return new AppUserDto(
				appUser.getId(),
				appUser.getUserName(),
				appUser.getEmailId(),
				appUser.getPassword(),
				appUser.getRoles()
				);
	}
}
