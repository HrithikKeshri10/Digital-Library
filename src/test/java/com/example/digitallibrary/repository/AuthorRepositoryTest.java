package com.example.digitallibrary.repository;

import com.example.digitallibrary.model.Author;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = {
        "spring.datasource.url = jbdc:h2:mem:testdb",
        "spring.jpa.hibernate.ddl-auto = create-drop"
})

public class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @BeforeEach
    public void setup() {
        Author a1 = Author.builder().id("1").email("a1@gmail.com").name("a1").
                build();
        authorRepository.save(a1);
        Author a2 = Author.builder().id("2").email("a2@gmail.com").name("a2").
                build();
        authorRepository.save(a2);
    }

    @Test
    public void testFindByEmail() {

        Author author = authorRepository.findAuthorByEmail("a1@gmail.com");
        assertEquals(author.getEmail(), "a1@gmail.com");
    }
}
