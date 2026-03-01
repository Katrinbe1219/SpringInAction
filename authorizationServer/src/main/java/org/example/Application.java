package org.example;

import org.example.users.User;
import org.example.users.UserRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public ApplicationRunner runner(UserRepository repo, PasswordEncoder enc){
        return args -> {
            try{
                repo.save(new User("tacochef", enc.encode("pass"),"ROLE_ADMIN"));
            }catch (Exception e){
                System.out.println(e);
            }
        };
    }
}
