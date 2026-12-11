package kh.edu.restfulapi.repository;

import kh.edu.restfulapi.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserRespoditoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByFullNameStartsWith(){
        String search = "c";
        List<User> users = userRepository.findByFullnameStartsWithIgnoreCase(search);
        users.forEach(user -> {
            IO.println("Found user: " + user.getFullname());
            IO.println("----------------------------------");
        });
    }

    @Test
    void testFindByFullNameContains(){
        String search = "e";
        List<User> users = userRepository.findByFullnameContainsIgnoreCase(search);
        users.forEach(user -> {
            IO.println("Found user: " + user.getFullname());
            IO.println("----------------------------------");
        });
    }


}

