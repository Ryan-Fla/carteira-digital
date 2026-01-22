package com.treina.dto;

import com.treina.model.User;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
 public class WalletResponse {
    private Long id;
    private BigDecimal balance;
    private User user;

    public WalletResponse(BigDecimal balance, User user) {
        this.balance = balance;
        this.user = user;
    }
}
