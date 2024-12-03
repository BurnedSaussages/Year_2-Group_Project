package uk.ac.cf.spring.team_4_project.hashing;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class HashingTests {
    @Test
    public void listOfOneHashesCorrectly(){
        // Given
        Hashing hashing = new Hashing();
        List<Object> list = new ArrayList<>();
        list.add("test1");

        // When
        String hashed_list = hashing.hashList(list);

        // Then
        assertTrue(hashing.hashChecker(hashed_list, list));
    }

    @Test
    public void listOfFiveHashesCorrectly(){
        // Given
        Hashing hashing = new Hashing();
        List<Object> list = new ArrayList<>();
        LocalDateTime time = LocalDateTime.now();
        list.add("test1");
        list.add(2);
        list.add("test3");
        list.add(4);
        list.add(time);

        // When
        String hashed_list = hashing.hashList(list);

        // Then
        assertTrue(hashing.hashChecker(hashed_list, list));
    }

    @Test
    public void listOfTenHashesCorrectly(){
        // Given
        Hashing hashing = new Hashing();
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
        String hashed_list = hashing.hashList(list);

        // Then
        assertTrue(hashing.hashChecker(hashed_list, list));
    }

    @Test
    public void listOfDifferentTypesHashesCorrectly(){
        // Given
        Hashing hashing = new Hashing();
        List<Object> list = new ArrayList<>();
        LocalDateTime time = LocalDateTime.now();
        list.add("test1");
        list.add(time);
        list.add(1);

        // When
        String hashed_list = hashing.hashList(list);

        // Then
        assertTrue(hashing.hashChecker(hashed_list, list));
    }

    @Test
    public void incorrectHashIsNotTrue(){
        // Given
        Hashing hashing = new Hashing();
        List<Object> list = new ArrayList<>();
        List<Object> bad_list = new ArrayList<>();
        LocalDateTime time = LocalDateTime.now();
        list.add("test1");
        list.add(time);
        bad_list.add(1);

        // When
        String hashed_list = hashing.hashList(list);

        // Then
        assertFalse(hashing.hashChecker(hashed_list, bad_list));
    }

    @Test
    public void hashWorksWithNoParameters(){
        // Given
        Hashing hashing = new Hashing();
        List<Object> list = new ArrayList<>();

        // When
        String hashed_list = hashing.hashList(list);

        // Then
        assertTrue(hashing.hashChecker(hashed_list, list));
    }

    @Test
    public void hashHandlesSpecialCharacters(){
        // Given
        Hashing hashing = new Hashing();
        List<Object> list = new ArrayList<>();
        list.add("test@gmail.com");
        list.add("&&");

        // When
        String hashed_list = hashing.hashList(list);

        // Then
        assertTrue(hashing.hashChecker(hashed_list, list));
    }

    @Test
    public void differentHashesForCaseSensitivity(){
        // Given
        Hashing hashing = new Hashing();
        List<Object> list = new ArrayList<>();
        list.add("hello");
        List<Object> list2 = new ArrayList<>();
        list.add("Hello");

        // When
        String hashed_list = hashing.hashList(list);
        String hashed_list2 = hashing.hashList(list2);

        // Then
        assertNotSame(hashed_list, hashed_list2);
    }

}
