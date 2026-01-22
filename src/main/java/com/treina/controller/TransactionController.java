package com.treina.controller;

import com.treina.dto.TransactionRequest;
import com.treina.dto.TransactionResponse;
import com.treina.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(name = "transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/transaction")
    public ResponseEntity<TransactionResponse> register (
            @RequestBody TransactionRequest transactionRequest){
        TransactionResponse response = transactionService.register(transactionRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
}
}
