package com.example.digitallibrary.service;

import com.example.digitallibrary.dto.response.BookFilterResponse;
import com.example.digitallibrary.enums.Operator;

import java.util.List;

public interface BookFilterStrategy {

    List<BookFilterResponse> getFilteredBooks(Operator operator, String value);
}
