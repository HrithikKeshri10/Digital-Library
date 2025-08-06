package com.example.digitallibrary.service.impl;

import com.example.digitallibrary.dto.request.TxnRequest;
import com.example.digitallibrary.exception.BookException;
import com.example.digitallibrary.exception.UserException;
import com.example.digitallibrary.model.Book;
import com.example.digitallibrary.model.Txn;
import com.example.digitallibrary.model.User;
import com.example.digitallibrary.repository.TxnRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TxnServiceTest {

    @Mock
    private TxnRepository txnRepository;

    @Mock
    private UserService userService;

    @Mock
    private BookService bookService;

    @InjectMocks
    private TxnService txnService;

    @Test
    public void testCreateNullUser() throws BookException, UserException {

        TxnRequest txnRequest = TxnRequest.builder().bookNo("bookNo").userEmail("email").build();
        when(userService.checkIfUserIsValid(any())).thenReturn(null);
        assertThrows(UserException.class, () -> txnService.create(txnRequest));
    }

    @Test
    public void testCreateNullBook() throws BookException, UserException {

        TxnRequest txnRequest = TxnRequest.builder().bookNo("bookNo").userEmail("email").build();
        User user = User.builder().id(1).email("user@gmail.com").build();

        when(userService.checkIfUserIsValid(any())).thenReturn(user);
        when(bookService.checkIfBookIsValid(any())).thenReturn(null);
        assertThrows(BookException.class, () -> txnService.create(txnRequest));
    }

    @Test
    public void testCalculateSettlementAmount() throws ParseException {

        ReflectionTestUtils.setField(txnService, "validUpto", 14);
        ReflectionTestUtils.setField(txnService, "finePerDay", 1);

        Date issuedDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").
                parse("2025-06-04 06:47:00");
        Txn txn = Txn.builder().id(1).issuedOn(issuedDate).build();

        Book book = Book.builder().securityAmount(100.0).id(1).build();

        assertEquals(100.0, txnService.calculateSettlementAmount(txn, book).get(1));
    }

}
