package uk.ac.cf.spring.team_4_project.hash;

import jakarta.validation.constraints.AssertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cglib.core.Local;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
public class HashTests {
    @Autowired
    private MockMvc mvc;

    @Test
    public void listOfOneHashesCorrectly(){
        // Given
        Hash hash = new Hash();
        List<Object> list = new ArrayList<>();
        list.add("test1");

        // When
        String hashed_list = hash.hash(list);

        // Then
        assertTrue(hash.hashChecker(hashed_list, list));
    }

    @Test
    public void listOfFiveHashesCorrectly(){
        // Given
        Hash hash = new Hash();
        List<Object> list = new ArrayList<>();
        LocalDateTime time = LocalDateTime.now();
        list.add("test1");
        list.add(2);
        list.add("test3");
        list.add(4);
        list.add(time);

        // When
        String hashed_list = hash.hash(list);

        // Then
        assertTrue(hash.hashChecker(hashed_list, list));
    }

    @Test
    public void listOfTenHashesCorrectly(){
        // Given
        Hash hash = new Hash();
        List<Object> list = new ArrayList<>();
        LocalDateTime time = LocalDateTime.now();
        list.add("test1");
        list.add(2);
        list.add("test3");
        list.add(4);
        list.add(time);
        list.add(6);
        list.add("test7");
        list.add(time);
        list.add(8);
        list.add("test9");
        list.add("test10");

        // When
        String hashed_list = hash.hash(list);

        // Then
        assertTrue(hash.hashChecker(hashed_list, list));
    }

    @Test
    public void listOfDifferentTypesHashesCorrectly(){
        // Given
        Hash hash = new Hash();
        List<Object> list = new ArrayList<>();
        LocalDateTime time = LocalDateTime.now();
        list.add("test1");
        list.add(time);
        list.add(1);

        // When
        String hashed_list = hash.hash(list);

        // Then
        assertTrue(hash.hashChecker(hashed_list, list));
    }

    @Test
    public void incorrectHashIsNotTrue(){
        // Given
        Hash hash = new Hash();
        List<Object> list = new ArrayList<>();
        List<Object> bad_list = new ArrayList<>();
        LocalDateTime time = LocalDateTime.now();
        list.add("test1");
        list.add(time);
        bad_list.add(1);

        // When
        String hashed_list = hash.hash(list);

        // Then
        assertFalse(hash.hashChecker(hashed_list, bad_list));
    }

    @Test
    public void hashWorksWithNoParameters(){
        // Given
        Hash hash = new Hash();
        List<Object> list = new ArrayList<>();

        // When
        String hashed_list = hash.hash(list);

        // Then
        assertTrue(hash.hashChecker(hashed_list, list));
    }

    @Test
    public void hashHandlesSpecialCharacters(){
        // Given
        Hash hash = new Hash();
        List<Object> list = new ArrayList<>();
        list.add("test@gmail.com");
        list.add("&&");

        // When
        String hashed_list = hash.hash(list);

        // Then
        assertTrue(hash.hashChecker(hashed_list, list));
    }

    @Test
    public void differentHashesForCaseSensitivity(){
        // Given
        Hash hash = new Hash();
        List<Object> list = new ArrayList<>();
        list.add("hello");
        List<Object> list2 = new ArrayList<>();
        list.add("Hello");

        // When
        String hashed_list = hash.hash(list);
        String hashed_list2 = hash.hash(list2);

        // Then
        assertNotSame(hashed_list, hashed_list2);
    }

}
