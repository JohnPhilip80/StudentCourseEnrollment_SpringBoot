package edu.cca.john.cse.servicecontract;

import edu.cca.john.cse.dto.AppUserDto;

public interface AuthService {
	AppUserDto registerUser(AppUserDto appUserDto);
	String loginUser(AppUserDto appUserDto);
}
