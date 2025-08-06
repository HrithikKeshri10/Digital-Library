package com.example.digitallibrary.service.impl;

import com.example.digitallibrary.dto.request.TxnRequest;
import com.example.digitallibrary.dto.request.TxnReturnRequest;
import com.example.digitallibrary.enums.TxnStatus;
import com.example.digitallibrary.exception.BookException;
import com.example.digitallibrary.exception.TxnException;
import com.example.digitallibrary.exception.UserException;
import com.example.digitallibrary.model.Book;
import com.example.digitallibrary.model.Txn;
import com.example.digitallibrary.model.User;
import com.example.digitallibrary.repository.TxnRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service

public class TxnService {

    @Autowired
    private TxnRepository txnRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private BookService bookService;

    @Value("${user.valid.days}")
    private int validUpto;

    @Value("${user.delayed.fine}")
    private int finePerDay;

    @Transactional(rollbackFor = {BookException.class, UserException.class})
    public String create(TxnRequest txnRequest) throws UserException, BookException {

        User userFromDb = userService.checkIfUserIsValid(txnRequest.getUserEmail());
        if (userFromDb == null) {
            throw new UserException("User is not valid");
        }

        Book bookFromDb = bookService.checkIfBookIsValid(txnRequest.getBookNo());
        if (bookFromDb == null) {
            throw new BookException("Book is not valid");
        }

        if (bookFromDb.getUser() != null) {
            throw new BookException("Book is not available for issuing");
        }

        return createTxn(userFromDb, bookFromDb);
    }

    @Transactional
    public String createTxn(User userFromDb, Book bookFromDb) {

        String txnId = UUID.randomUUID().toString();
        Txn txn = Txn.builder().
                txnId(txnId).
                txnStatus(TxnStatus.ISSUED).
                user(userFromDb).
                book(bookFromDb).
                issuedOn(new Date()).
                build();

        txnRepository.save(txn);
        bookService.markBookUnavailable(bookFromDb, userFromDb);
        return txnId;
    }

    @Transactional(rollbackFor = {BookException.class, UserException.class})
    public Double returnTxn(TxnReturnRequest txnReturnRequest) throws UserException, BookException {

        User userFromDb = userService.checkIfUserIsValid(txnReturnRequest.getUserEmail());
        if (userFromDb == null) {
            throw new UserException("User is not valid");
        }

        Book bookFromDb = bookService.checkIfBookIsValid(txnReturnRequest.getBookNo());
        if (bookFromDb == null) {
            throw new BookException("Book is not valid");
        }

        if (bookFromDb.getUser() != null && bookFromDb.getUser().equals(userFromDb)) {

            Txn txnFromDb = txnRepository.findByTxnId(txnReturnRequest.getTxnId());
            if(txnFromDb == null) {
                throw new TxnException("No transaction found with this txnId");
            }

            List<Double> list =  calculateSettlementAmount(txnFromDb, bookFromDb);
            Double amount = list.get(1);

            if (amount == bookFromDb.getSecurityAmount()) {
                txnFromDb.setTxnStatus(TxnStatus.RETURNED);
            } else {
                txnFromDb.setTxnStatus(TxnStatus.FINED);
            }

            txnFromDb.setSettlementAmount(amount);
            txnFromDb.setSubmittedOn(new Date(list.getFirst().longValue()));
            bookFromDb.setUser(null);
            txnRepository.save(txnFromDb);

            return amount;
        } else {
            throw new TxnException("Book is assigned to someone else or not at all assigned");
        }
    }

    public List<Double> calculateSettlementAmount(Txn txn, Book book) {

        List<Double> list = new ArrayList<>();

        long issueTime = txn.getIssuedOn().getTime();
        long returnTime = System.currentTimeMillis();
        long diff = returnTime - issueTime;
        int daysPassed = (int) TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);

        list.add((double) returnTime);

        if (daysPassed > validUpto) {
            int fineAmount = (daysPassed - validUpto) * finePerDay;
            list.add(book.getSecurityAmount() - fineAmount);
            return list;
        }
        list.add(book.getSecurityAmount());
        return list;
    }
}
