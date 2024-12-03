package uk.ac.cf.spring.team_4_project.hash;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Hash {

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
        System.out.println(concat_params);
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

    public static void main(String[] args) {
        LocalDateTime time = LocalDateTime.now();
        Hash hash = new Hash();
        List<Object> list = new ArrayList<>();
        list.add("Staff");
        list.add("guy@gmail.com");
        list.add(time);
        String hashed_details = hash.hash(list);
        System.out.println(hashed_details);
        System.out.println(hash.hashChecker(hashed_details, list));

    }
}
