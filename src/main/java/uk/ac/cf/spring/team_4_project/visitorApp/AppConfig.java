package uk.ac.cf.spring.team_4_project.visitorApp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import uk.ac.cf.spring.team_4_project.User;

@Configuration
public class AppConfig {
    @Bean
    public User user() {
        return new User("name", "STAFF", 1, 1);
    }

}
