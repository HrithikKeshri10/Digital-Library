package com.example.digitallibrary.service.impl;

import com.example.digitallibrary.dto.request.BookCreationRequest;
import com.example.digitallibrary.dto.response.BookCreationResponse;
import com.example.digitallibrary.dto.response.BookFilterResponse;
import com.example.digitallibrary.enums.BookFilter;
import com.example.digitallibrary.enums.Operator;
import com.example.digitallibrary.model.Author;
import com.example.digitallibrary.model.Book;
import com.example.digitallibrary.model.User;
import com.example.digitallibrary.repository.BookRepository;
import com.example.digitallibrary.service.BookFilterFactory;
import com.example.digitallibrary.service.BookFilterStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service

public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorService authorService;

    @Autowired
    private BookFilterFactory bookFilterFactory;

    public BookCreationResponse addBook(BookCreationRequest request) {

        Author authorFromDb = authorService.findAuthorInDb(request.getAuthorEmail());
//        if(authorFromDb == null) {
//            authorFromDb = authorService.saveMyAuthor(Author.builder().
//                    email(request.getAuthorEmail()).
//                    name(request.getAuthorName()).
//                    id(UUID.randomUUID().toString()).
//                    build());
//        }

        Book book = request.toBook();

        if (authorFromDb == null) {
            authorFromDb = Author.builder().
                    email(request.getAuthorEmail()).
                    name(request.getAuthorName()).
                    id(UUID.randomUUID().toString()).
                    build();
        }
        book.setAuthor(authorFromDb);

        book = bookRepository.save(book);

        return BookCreationResponse.builder().
                bookNo(book.getBookNo()).
                bookName(book.getTitle()).
                build();
    }

    public List<BookFilterResponse> filter(BookFilter filterBy, Operator operator, String value) {

        BookFilterStrategy strategy = bookFilterFactory.getStrategy(filterBy);
        return strategy.getFilteredBooks(operator, value);
    }

    public Book checkIfBookIsValid(String bookNo) {
        List<Book> books = bookRepository.findByBookNo(bookNo);

        if(books.isEmpty()) {
            return null;
        }

        return books.get(0);
    }

    public void markBookUnavailable(Book bookFromDb, User userFromDb) {
        bookFromDb.setUser(userFromDb);
        bookRepository.save(bookFromDb);
    }
}