package org.example.security;

import org.example.models.User;
import org.example.repositories.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {

    @Bean
    //password encoder
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService (UserRepository rep){

        return username -> {
            User user = rep.findByUsername(username);
            if (user != null) { return user;}
            throw new UsernameNotFoundException("User not found: " + username);
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
         http.authorizeHttpRequests(auth -> auth
                         .requestMatchers("/design", "/orders").hasRole("USER")
                 //.anyRequest().authenticated() - только сначала permit
                         .requestMatchers("/", "/**").permitAll()


                 )
                 .formLogin(form -> form
                         .loginPage("/login") // bit it is not controller which handles that request at this path
                         .permitAll()
                         .defaultSuccessUrl("/design", true)

                 );
           return http.build();
    }

//    @Bean
//    public SecurityFilterChain filterChainTwo(HttpSecurity http) throws Exception{
//        http.oauth2Login(oath -> oath.loginPage("/facebook"));
//        return http.build();
//    }


}
