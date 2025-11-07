package net.serghini.tpmicroservicessecdatabase;

import net.serghini.tpmicroservicessecdatabase.configuration.RsaKeys;
import net.serghini.tpmicroservicessecdatabase.service.AccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EnableConfigurationProperties(RsaKeys.class)
public class TpMicroservicesSecDatabaseApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpMicroservicesSecDatabaseApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunnerUserDetails(AccountService accountService) {
        return args -> {
            accountService.addNewRole("USER");
            accountService.addNewRole("ADMIN");
            accountService.addNewUser("user","123","123");
            accountService.addNewUser("admin","123","123");
            accountService.addRoleToUser("user","USER");
            //accountService.addRoleToUser("admin","USER");
            accountService.addRoleToUser("admin","ADMIN");


        };
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
