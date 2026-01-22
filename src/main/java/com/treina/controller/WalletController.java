package com.treina.controller;


import com.treina.dto.WalletRequest;
import com.treina.dto.WalletResponse;
import com.treina.model.Wallet;
import com.treina.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(name = "wallet")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;
    @PostMapping("/wallet")
    public ResponseEntity<WalletResponse> create(
            @RequestBody WalletRequest walletRequest
    ){
        WalletResponse response = walletService.createWallet(walletRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/{id} wallet")
    public ResponseEntity<Wallet> findById(
            @PathVariable Long id
    ) {
        Optional<Wallet> user = walletService.findById(id);

        return user
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id} wallet")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        walletService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
