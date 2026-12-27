package com.project;

import com.project.repository.UserDetailsRepository;
import com.project.entity.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserInitializer {

    @Bean
    public CommandLineRunner createAdminUser(
            UserDetailsRepository repository,
            PasswordEncoder passwordEncoder
    ){
        return args -> {
            if(repository.findByUserName("Isha").isEmpty()){

                User admin = new User();
                admin.setUserName("Isha");
                admin.setUserEmail("ishakhetarpal@gmail.com");
                admin.setPassword(
                        passwordEncoder.encode("isha1234")
                );
                admin.setRole("Admin");

                repository.save(admin);

                System.out.println("Default admin created!");
            }
        };
    }
}
