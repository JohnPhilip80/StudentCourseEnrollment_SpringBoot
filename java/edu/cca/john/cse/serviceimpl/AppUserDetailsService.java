package edu.cca.john.cse.serviceimpl;

import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import edu.cca.john.cse.model.AppUser;
import edu.cca.john.cse.repository.AppUserRepository;

@Service
public class AppUserDetailsService implements UserDetailsService {
	@Autowired
	private AppUserRepository repo;
	@Override
	public UserDetails loadUserByUsername(String emailId) throws UsernameNotFoundException {
		AppUser appUser = repo.findByEmailId(emailId);
		if(appUser == null)
			throw new UsernameNotFoundException("User not found with username: " + emailId);
		return User
				.builder()
				.username(appUser.getEmailId())
				.password(appUser.getPassword())
				.authorities(appUser.getRoles().stream()
						.map(role -> new SimpleGrantedAuthority(role.getRoleName().name()))
						.collect(Collectors.toList()))
				.build();
	}
}
