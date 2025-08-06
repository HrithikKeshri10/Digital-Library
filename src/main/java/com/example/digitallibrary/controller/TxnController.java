package com.example.digitallibrary.controller;

import com.example.digitallibrary.dto.request.TxnRequest;
import com.example.digitallibrary.dto.request.TxnReturnRequest;
import com.example.digitallibrary.exception.BookException;
import com.example.digitallibrary.exception.UserException;
import com.example.digitallibrary.service.impl.TxnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
//@Validated
@RequestMapping("/txn")

public class TxnController {

    @Autowired
    private TxnService txnService;

    @PostMapping("/issue")
    public ResponseEntity<String> create(@RequestBody @Validated TxnRequest txnRequest) throws UserException, BookException {

        String txnId =  txnService.create(txnRequest);
        if (txnId != null || !txnId.isEmpty()) {
            return new ResponseEntity<>(txnId, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @PutMapping("/return")
    public Double returnTxn(@RequestBody TxnReturnRequest txnReturnRequest) throws BookException, UserException {
        return txnService.returnTxn(txnReturnRequest);
    }
}