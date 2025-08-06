package com.example.digitallibrary.controller;

import com.example.digitallibrary.dto.request.BookCreationRequest;

import com.example.digitallibrary.dto.response.BookCreationResponse;
import com.example.digitallibrary.dto.response.BookFilterResponse;
import com.example.digitallibrary.enums.BookFilter;
import com.example.digitallibrary.enums.Operator;
import com.example.digitallibrary.service.impl.BookService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")

public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/addBook")
    public BookCreationResponse addBook(@RequestBody @Validated BookCreationRequest request) {
        return bookService.addBook(request);
    }

    @GetMapping("/filter")
    public List<BookFilterResponse> filteredBook(
            @NotNull(message = "filterBy must not be null") @RequestParam("filterBy") BookFilter filterBy,
            @NotNull(message = "operator must not be null") @RequestParam("operator") Operator operator,
            @NotBlank(message = "value must not be blank") @RequestParam("value") String value) {

        return bookService.filter(filterBy, operator, value);
    }
}
