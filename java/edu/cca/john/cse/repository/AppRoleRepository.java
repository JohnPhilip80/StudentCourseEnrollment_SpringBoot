package edu.cca.john.cse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.cca.john.cse.model.AppRole;
import edu.cca.john.cse.model.EAppRole;

public interface AppRoleRepository extends JpaRepository<AppRole,Long> {
	AppRole getAppRoleByRoleName(EAppRole roleName);
}

