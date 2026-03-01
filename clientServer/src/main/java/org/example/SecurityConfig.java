package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws  Exception{
        http.authorizeHttpRequests(auth ->
                                auth.requestMatchers(
                                        "/login",
                                        "/oauth2/**",
                                        "/login/oauth2/**"
                                ).permitAll()
                        .anyRequest().authenticated())
                .oauth2Login(
                       Customizer.withDefaults()
//                        log ->
//                                log
//                                .loginPage("/oauth2/authorization/taco-admin-client")

                );

                //.oauth2Client(Customizer.withDefaults());


        return http.build();
    }

//    @Bean
//    @RequestScope
//    public IngredientService ingredientService(OAuth2AuthorizedClientService clientService){
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//        String accessToken = null;
//
//        if (!(auth instanceof OAuth2AuthenticationToken oauthToken_)) {
//            return new RestIngredients(null); // или выбросить исключение
//        }
//
//
//        OAuth2AuthenticationToken oauthToken = oauthToken_;
//        String clientRegistrationId = oauthToken.getAuthorizedClientRegistrationId();
//
//        if (clientRegistrationId.equals("taco-admin-client")){
//            OAuth2AuthorizedClient client = clientService.loadAuthorizedClient(
//                    clientRegistrationId, oauthToken.getName()
//            );
//            accessToken = client.getAccessToken().getTokenValue();
//        }
//
//
//        return new RestIngredients(accessToken);
//
//    }
}
