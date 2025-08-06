package com.example.digitallibrary.aspects;

import com.example.digitallibrary.dto.request.TxnRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component

public class ServiceParamPrinter {

    @Pointcut("execution(* com.example.digitallibrary.service.impl.TxnService.create(com.example.digitallibrary.dto.request.TxnRequest))")
    public void txnServiceCreateMethod() {}

    @Before(value = "txnServiceCreateMethod() && args(txnRequest)")
    public void txnServiceAdvice(TxnRequest txnRequest) {

        System.out.println(txnRequest);
    }
}
