package com.example.digitallibrary.service.impl;

import com.example.digitallibrary.dto.response.BookFilterResponse;
import com.example.digitallibrary.enums.Operator;
import com.example.digitallibrary.service.BookFilterStrategy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component

public class BookTitleFilterImpl implements BookFilterStrategy {

    @Override
    public List<BookFilterResponse> getFilteredBooks(Operator operator, String value) {
        return List.of();
    }
}
