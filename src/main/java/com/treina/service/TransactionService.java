package com.treina.service;

import com.treina.dto.TransactionRequest;
import com.treina.dto.TransactionResponse;
import com.treina.model.Transaction;
import com.treina.model.TransactionType;
import com.treina.model.Wallet;
import com.treina.repository.TransactionRepository;
import com.treina.repository.WalletRepository;
 import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;

    @Transactional
    public TransactionResponse register(TransactionRequest dto) {

         Wallet wallet = walletRepository.findById(dto.getWalletId())
                .orElseThrow(() -> new RuntimeException("Carteira não encontrada"));

         BigDecimal amount = dto.getAmount();
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("O valor deve ser maior que zero");
        }

         if (dto.getType() == TransactionType.EXPENSE) {

            if (wallet.getBalance().compareTo(amount) < 0) {
                throw new RuntimeException("Saldo insuficiente");
            }

            wallet.setBalance(wallet.getBalance().subtract(amount));

        } else if (dto.getType() == TransactionType.INCOME) {

            wallet.setBalance(wallet.getBalance().add(amount));

        } else {
            throw new RuntimeException("Tipo de transação inválido");
        }

         Transaction transaction = new Transaction();

         transactionRepository.save(transaction);
        walletRepository.save(wallet);

         return new TransactionResponse(
                 transaction.getAmount(),
                transaction.getType(),
                transaction.getDescription(),
                transaction.getCreatedAt()
        );
    }
}
