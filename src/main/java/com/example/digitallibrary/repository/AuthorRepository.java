package com.example.digitallibrary.repository;

import com.example.digitallibrary.model.Author;
import com.example.digitallibrary.model.AuthorCompositeKey;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, AuthorCompositeKey> {

    Author findAuthorByEmail(String email);

}
