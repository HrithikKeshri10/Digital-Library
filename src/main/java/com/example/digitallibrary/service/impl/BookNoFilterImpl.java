package com.example.digitallibrary.service.impl;

import com.example.digitallibrary.dto.response.BookFilterResponse;
import com.example.digitallibrary.enums.Operator;
import com.example.digitallibrary.model.Book;
import com.example.digitallibrary.repository.BookRepository;
import com.example.digitallibrary.service.BookFilterStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component

public class BookNoFilterImpl implements BookFilterStrategy {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<BookFilterResponse> getFilteredBooks(Operator operator, String value) {

        if (!operator.equals(Operator.EQUALS)) {
            throw new IllegalArgumentException("Only equals is accepted with Book no");
        }
        List<Book> books = bookRepository.findByBookNo(value);

        return books.
                stream().
                map(book -> convertToBookFilterResponse(book)).
                collect(Collectors.toList());
    }

    private BookFilterResponse convertToBookFilterResponse(Book book) {
        return BookFilterResponse.builder().
                bookNo(book.getBookNo()).
                bookName(book.getTitle()).
                bookType(book.getBookType()).
                authorName(book.getAuthor().getName()).
                authorEmail(book.getAuthor().getEmail()).
                build();
    }
}

