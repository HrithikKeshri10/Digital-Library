package com.example.digitallibrary.service.impl;

import com.example.digitallibrary.model.Author;
import com.example.digitallibrary.repository.AuthorRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;


    public Author findAuthorInDb(@NotBlank(message = "author email must not be blank") String authorEmail) {
        return authorRepository.findAuthorByEmail(authorEmail);
    }

    public Author saveMyAuthor(Author author) {
        return authorRepository.save(author);
    }
}
