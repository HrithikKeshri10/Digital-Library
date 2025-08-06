package com.example.digitallibrary.repository;

import com.example.digitallibrary.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = {
        "spring.datasource.url = jbdc:h2:mem:testdb",
        "spring.jpa.hibernate.ddl-auto = create-drop"
})

public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    public void setup() {

        User user1 = User.builder().name("Mohit").email("mohit@gmail.com").build();
        userRepository.save(user1);
        User user2 = User.builder().name("Mohit").email("mohit2@gmail.com").build();
        userRepository.save(user2);
    }

    @Test
    public void testFindByName() {
        List<User> users = userRepository.findByName("Mohit");
        assertEquals(2, users.size());
    }
}
