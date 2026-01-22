package com.treina.dto;

import com.treina.model.TransactionType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@RequiredArgsConstructor
public class TransactionRequest {
    private BigDecimal amount;
    private TransactionType type;
    private String description;
    private Long walletId;
}
