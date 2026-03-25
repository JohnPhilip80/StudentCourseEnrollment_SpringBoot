package edu.cca.john.cse.serviceimpl;

import java.util.HashSet;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import edu.cca.john.cse.dto.AppUserDto;
import edu.cca.john.cse.exception.UserAlreadyExistsException;
import edu.cca.john.cse.jwt.JwtUtil;
import edu.cca.john.cse.mapper.AppUserMapper;
import edu.cca.john.cse.model.AppRole;
import edu.cca.john.cse.model.AppUser;
import edu.cca.john.cse.model.EAppRole;
import edu.cca.john.cse.repository.AppRoleRepository;
import edu.cca.john.cse.repository.AppUserRepository;
import edu.cca.john.cse.servicecontract.AuthService;
@Service
public class AuthServiceImpl implements AuthService {
	@Autowired private AppUserRepository userRepo;
	@Autowired private PasswordEncoder pwdEncoder;
	@Autowired private AppRoleRepository roleRepo;
	@Autowired private AuthenticationManager authManager;
    @Autowired private JwtUtil jwtUtil;
	@Autowired private AppUserDetailsService userDetailsService;
	
	/*@Override
	public RegisterDto registerUser(RegisterDto registerDto) {
		if(userRepo.findByEmailId(registerDto.getEmailId())!=null)
			throw new UserAlreadyExistsException("User Already Registered!");
		AppUser appUser = new AppUser();
		appUser.setUserName(registerDto.getUserName());
		appUser.setEmailId(registerDto.getEmailId());
		appUser.setPassword(pwdEncoder.encode(registerDto.getPassword()));
		Set<AppRole> userRoles = new HashSet<AppRole>();
		userRoles.add(roleRepo.getAppRoleByRoleName(EAppRole.ROLE_STUDENT));
		appUser.setRoles(userRoles);
		AppUser savedUser = userRepo.save(appUser);
		return new RegisterDto(
				savedUser.getUserName(),savedUser.getEmailId(),savedUser.getPassword());
	}*/
	
	@Override
	public AppUserDto registerUser(AppUserDto appUserDto) {
		if(userRepo.findByEmailId(appUserDto.getEmailId())!=null)
			throw new UserAlreadyExistsException("User Already Registered!");
		AppUser appUser = AppUserMapper.mapToAppUser(appUserDto);
		appUser.setPassword(pwdEncoder.encode(appUser.getPassword()));
		Set<AppRole> userRoles = new HashSet<AppRole>();
		userRoles.add(roleRepo.getAppRoleByRoleName(EAppRole.ROLE_STUDENT));
		appUser.setRoles(userRoles);
		AppUser savedUser = userRepo.save(appUser);
		return AppUserMapper.mapToAppUserDto(savedUser);
	}
	
	
	
	
	/*@Override
	public String loginUser(LoginDto loginDto) {
		authManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						loginDto.getEmailId(),loginDto.getPassword()));
		UserDetails userDetails = userDetailsService
				.loadUserByUsername(loginDto.getEmailId());
		return jwtUtil.generateToken(userDetails);
	}*/
	
	@Override
	public String loginUser(AppUserDto appUserDto) {
		authManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						appUserDto.getEmailId(),appUserDto.getPassword()));
		UserDetails userDetails = userDetailsService
				.loadUserByUsername(appUserDto.getEmailId());
		return jwtUtil.generateToken(userDetails);
	}
}
