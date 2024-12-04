package uk.ac.cf.spring.team_4_project.security;

import jakarta.servlet.annotation.ServletSecurity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;


import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
//    @Autowired
//    private DataSource dataSource;
    // This stores all the url endpoints that will be accessible by all users of the web app
    public static final String[] ENDPOINT_WHITELIST = {
            "/", "/css/**","/visitor-app", "/img/**", "/fonts/**", "/contact", "/temp/**", "/newStaff", "/error/**", "/error", "/js/**", "/staff/scannedQR", "/visitor-app", "/staff/scanQR",
};
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .authorizeHttpRequests(request -> request
                        .requestMatchers(ENDPOINT_WHITELIST).permitAll()
                        // this will make sure that only users that have not already authenticated with oauth2 can access the authenticate page
                        .requestMatchers("/authenticate").not().hasAuthority("OIDC_USER")
                        .requestMatchers("/visitor_staff_redirect").authenticated()
                        // this ensures that only users that have authenticated with osuath2 can access the 'request-access' page
                        .requestMatchers("/visitor/**").hasAnyAuthority("ROLE_VISITOR", "ROLE_PRE_VISITOR")

                        .requestMatchers("/staff/homepage").hasAnyRole("STAFF", "ADMIN")
                        .requestMatchers("/visitor/home").hasRole("VISITOR"))
                        //.requestMatchers("/admin/homepage").hasRole("ADMIN")
                        //.requestMatchers("/staff/scanQR").hasRole("STAFF")

                        // ensures a staff member is authenticated to access the homepage
                // this sets the login for oauth2 to the 'authenticate' url and ensures that once they have successfully authenticated, are redirected to the 'request-access' url
                .oauth2Login(oauth2Login -> oauth2Login
                        .loginPage("/authenticate")
                        .defaultSuccessUrl("/visitor_staff_redirect"))
                .exceptionHandling(exceptionHandling -> exceptionHandling
                        .accessDeniedPage("/error/403")
                )
                .formLogin(withDefaults());


        return httpSecurity.build();
    }

//    @Bean

}
