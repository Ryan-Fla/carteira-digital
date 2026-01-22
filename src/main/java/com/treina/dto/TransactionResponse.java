package com.treina.dto;

import com.treina.model.TransactionType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
 public class TransactionResponse {
    private Long id;
    private BigDecimal amount;
    private TransactionType type;
    private String description;
    private LocalDateTime createdAt;

    public TransactionResponse(BigDecimal amount, TransactionType type, String description, LocalDateTime createdAt) {
        this.amount = amount;
        this.type = type;
        this.description = description;
        this.createdAt = createdAt;
    }
}
