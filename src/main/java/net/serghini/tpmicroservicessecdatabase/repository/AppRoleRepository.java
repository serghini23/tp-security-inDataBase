package net.serghini.tpmicroservicessecdatabase.repository;


import net.serghini.tpmicroservicessecdatabase.entities.AppRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppRoleRepository extends JpaRepository<AppRole, String> {
}
