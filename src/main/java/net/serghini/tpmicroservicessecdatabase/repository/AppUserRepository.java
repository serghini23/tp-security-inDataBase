package net.serghini.tpmicroservicessecdatabase.repository;


import net.serghini.tpmicroservicessecdatabase.entities.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, String> {
    AppUser findByUsername(String username);
}
