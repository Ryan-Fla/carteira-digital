package com.treina.config;

import com.treina.model.Transaction;
import com.treina.model.TransactionType;
import com.treina.model.User;
import com.treina.model.Wallet;
import com.treina.repository.TransactionRepository;
import com.treina.repository.UserRepository;
import com.treina.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public void run(String... args) {

         if (userRepository.count() > 0) {
            return;
        }

         User user = new User(
                "Ryan",
                "ryan@email.com"
        );
        userRepository.save(user);

         Wallet wallet = new Wallet(
                new BigDecimal("1000.00"),
                user
        );
        walletRepository.save(wallet);

         Transaction income = new Transaction(
                null,
                new BigDecimal("500.00"),
                TransactionType.INCOME,
                "Salário",
                LocalDateTime.now(),
                wallet
        );
        transactionRepository.save(income);

        Transaction expense = new Transaction(
                null,
                new BigDecimal("200.00"),
                TransactionType.EXPENSE,
                "Mercado",
                LocalDateTime.now(),
                wallet
        );
        transactionRepository.save(expense);

        System.out.println("✅ DataLoader executado com sucesso");
    }
}
