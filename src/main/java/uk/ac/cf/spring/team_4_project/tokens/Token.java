package uk.ac.cf.spring.team_4_project.tokens;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

public class Token {
    // Encoder used for hashing and comparing hashed values.
    @Bean
    public PasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }

    // Function used to hash data passed in through parameters to return a token
    // String role - Role of user being generated: visitor/staff
    // String email - Email of user being generated
    // LocalDateTime time - Time of user generation
    public String generateUserToken(String role, String email, LocalDateTime time){
        String datetime = String.valueOf(time);
        String token = role + "-" + email + "-" + datetime;
        return encoder().encode(token);
    }

    // Used to compare hashed password with user inputted data
    // String old_token: Already hashed token
    // String role: Role of user whose token is being checked
    // String email: Email of user whose email is being checked
    // LocalDateTime time: Time of creation of user being checked
    public Boolean compareEncryptions(String old_token, String role, String email, LocalDateTime time){
        String new_token = role + "-" + email + "-" + time;
        return encoder().matches(new_token, old_token);
    }

    public static void main(String[] args) {
        LocalDateTime time = LocalDateTime.now();
        Token token = new Token();
        String hashed_token = token.generateUserToken("Staff", "guy@gmail.com", time);
        Boolean tokens = token.compareEncryptions(hashed_token, "Staff", "guy@gmail.com", time);
        System.out.println(tokens);
    }
}
