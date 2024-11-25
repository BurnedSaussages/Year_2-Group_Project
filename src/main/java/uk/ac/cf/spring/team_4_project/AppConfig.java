package uk.ac.cf.spring.team_4_project;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public User user() {
        return new User("name", "staff", 0);
    }
}
