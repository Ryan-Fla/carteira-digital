package com.treina.service;

import com.treina.dto.UserResponse;
import com.treina.dto.WalletRequest;
import com.treina.dto.WalletResponse;
import com.treina.model.User;
import com.treina.model.Wallet;
import com.treina.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletResponse createWallet(WalletRequest walletRequest){
        Wallet wallet = new Wallet(walletRequest.getBalance(), walletRequest.getUser());

        return new WalletResponse(walletRequest.getBalance(), walletRequest.getUser());

    }
    public void delete(Long id){
        walletRepository.deleteById(id);
    }
    public Optional<Wallet> findById(Long id){
        return walletRepository.findById(id);
    }
}
