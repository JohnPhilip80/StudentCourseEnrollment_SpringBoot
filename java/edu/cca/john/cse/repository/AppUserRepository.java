package edu.cca.john.cse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.cca.john.cse.model.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser,Long> {
	AppUser findByEmailId(String emailId);
}

