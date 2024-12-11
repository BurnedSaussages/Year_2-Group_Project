package uk.ac.cf.spring.team_4_project.security;

import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizedClientRepository;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.DefaultOAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizationRequestRedirectFilter;
import org.springframework.security.oauth2.core.endpoint.OAuth2AuthorizationRequest;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;


import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
//    @Autowired
//    private DataSource dataSource;
    // This stores all the url endpoints that will be accessible by all users of the web app
    public static final String[] ENDPOINT_WHITELIST = {
            "/", "/css/**","/visitor-app", "/img/**", "/fonts/**", "/contact", "/temp/**", "/error/**", "/error", "/js/**", "/staff/scannedQR", "/visitor-app", "/staff/scanQR", "/staff/create-site","/staff/edit-site", "/staff/delete-site/{locationName}","/staff/edit-site/**"

    };
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity,ClientRegistrationRepository clientRegistrationRepository) throws Exception {
        httpSecurity
                .authorizeHttpRequests(request -> request
                        .requestMatchers(ENDPOINT_WHITELIST).permitAll()
                        // this will make sure that only users that have not already authenticated with oauth2 can access the authenticate page
                        .requestMatchers("/authenticate").not().hasAuthority("OIDC_USER")
                        .requestMatchers("/visitor_staff_redirect").authenticated()

                        // this ensures that only users that have authenticated with ouath2 can access the 'request-access' page
                        // checks the roles for accessing each url

                        .requestMatchers("/staff/homepage","/staff/scannedQR","/staff/scanQR", "/staff/QR").hasAnyRole("STAFF", "ADMIN")
                        .requestMatchers("/visitor/home").hasRole("VISITOR")
                        .requestMatchers("/visitor/request-access").hasRole("PRE_VISITOR")
                        .requestMatchers("/visitor/visitor_waiting").hasAnyRole("PRE_VISITOR","WAITING_VISITOR")
                        .requestMatchers("/newStaff").hasRole("ADMIN"))

                        //.requestMatchers("/admin/homepage")l.hasRole("ADMIN")
                        //.requestMatchers("/staff/scanQR").hasRole("STAFF")
                        // ensures a staff member is authenticated to access the homepage
                // this sets the login for oauth2 to the 'authenticate' url and ensures that once they have successfully authenticated, are redirected to the 'request-access' url
                .oauth2Login(oauth2Login -> oauth2Login
                        .loginPage("/authenticate")
                        .defaultSuccessUrl("/visitor_staff_redirect",true)
                        .authorizationEndpoint(authorizationEndpoint ->
                                authorizationEndpoint.authorizationRequestResolver(
                                        new CustomLoginResolver(clientRegistrationRepository)
                                )
                        )
                )
                .exceptionHandling(exceptionHandling -> exceptionHandling
                        .accessDeniedPage("/error/403")
                )
                .formLogin(withDefaults())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .deleteCookies("JSESSIONID"));

        return httpSecurity.build();
    }
}
