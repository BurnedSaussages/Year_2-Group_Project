package uk.ac.cf.spring.team_4_project.security;

import jakarta.servlet.annotation.ServletSecurity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
//    @Autowired
//    private DataSource dataSource;

    public static final String[] ENDPOINT_WHITELIST = {
        "/", "/css/**"
    };
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .authorizeHttpRequests(request -> request
                        .requestMatchers(ENDPOINT_WHITELIST).permitAll()
                        .requestMatchers("/visitor/authenticate").not().hasAuthority("OIDC_USER")
                        .requestMatchers("/visitor/request-access").hasAuthority("OIDC_USER"))
                .oauth2Login(oauth2Login -> oauth2Login
                        .loginPage("/visitor/authenticate")
                        .defaultSuccessUrl("/visitor/request-access"))

                .formLogin(withDefaults());


        return httpSecurity.build();
    }

//    @Bean

}
