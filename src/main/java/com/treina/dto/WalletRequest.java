package com.treina.dto;

import com.treina.model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


import java.math.BigDecimal;

@Getter
@Setter
@RequiredArgsConstructor
public class WalletRequest {
    private BigDecimal balance;
    private User user;
}
