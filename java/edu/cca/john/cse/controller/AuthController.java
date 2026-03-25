package edu.cca.john.cse.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.cca.john.cse.dto.AppUserDto;
import edu.cca.john.cse.servicecontract.AuthService;

@RestController
@RequestMapping("api/auth")
public class AuthController {
	@Autowired private AuthService authService;
	@PostMapping("/register")
	public ResponseEntity<AppUserDto> registerUser(
			@RequestBody AppUserDto appUserDto){
		return new ResponseEntity<AppUserDto>(
				authService.registerUser(appUserDto),HttpStatus.CREATED);
	}
	@PostMapping("/login")
    public ResponseEntity<String> login(
    		@RequestBody AppUserDto appUserDto) {
		return new ResponseEntity<String>(
				authService.loginUser(appUserDto),HttpStatus.CREATED);
    }
}
