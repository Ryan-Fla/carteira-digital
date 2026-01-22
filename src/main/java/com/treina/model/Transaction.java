package com.treina.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@NoArgsConstructor
@Getter
@Setter
public class Transaction {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private BigDecimal amount;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private TransactionType type;

        @Column(nullable = false)
        private String description;

        @Column(nullable = false)
        private LocalDateTime createdAt;

        @ManyToOne
        @JoinColumn(name = "wallet_id", nullable = false)
        private Wallet wallet;

        public Transaction(Long id, BigDecimal amount, TransactionType type, String description, LocalDateTime createdAt, Wallet wallet) {
                this.id = id;
                this.amount = amount;
                this.type = type;
                this.description = description;
                this.createdAt = createdAt;
                this.wallet = wallet;
        }
}
