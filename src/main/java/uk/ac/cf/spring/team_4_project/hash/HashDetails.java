package uk.ac.cf.spring.team_4_project.hash;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
public class HashDetails {

    // Encoder used for hashing and comparing hashed values.
    @Bean
    public PasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }

    // Function to hash a variable amount of inputs
    // List<Object> hashedDetails: List of data being hashed
    // Return a hashed string
    public String hash(List<Object> hashed_details){
        StringBuilder concat_params = new StringBuilder();
        for(Object detail : hashed_details){
            concat_params.append(detail.toString());
        }
        // REMOVE ME!
//        System.out.println(concat_params);
        return encoder().encode(concat_params);
    }

    // This is a generic function should something else need hash checking other than user token details
    // String hashed: Data that has already been hashed
    // List<Object> : Variable list of objects that will be compared to already hashed data
    // Returns boolean on whether the data matches or not
    public Boolean hashChecker(String hashed, List<Object> hash_to_compare){
        StringBuilder concat_params = new StringBuilder();
        for(Object detail : hash_to_compare){
            concat_params.append(detail.toString());
        }
        return encoder().matches(concat_params, hashed);
    }
    public Boolean hashChecker(String hashed, String string_to_compare) {
        return encoder().matches(string_to_compare, hashed);
    }
}
