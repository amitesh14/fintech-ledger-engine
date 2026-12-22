package fintech_ledger_engine.fintech_ledger.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fintech_ledger_engine.fintech_ledger.dto.CreateWalletRequest;
import fintech_ledger_engine.fintech_ledger.dto.WalletResponse;
import fintech_ledger_engine.fintech_ledger.service.WalletService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api/wallets")
@RequiredArgsConstructor
public class WalletController {
    private final WalletService walletService;
    @PostMapping
    public ResponseEntity<WalletResponse> createWallet(@RequestBody CreateWalletRequest request ) {
        //TODO: process POST request
        
        return ResponseEntity.status(HttpStatus.CREATED).body(walletService.createWallet(request));
    }
    @GetMapping("/{id}")
    public ResponseEntity<WalletResponse> getWalletById(@PathVariable Long id) {
       return ResponseEntity.ok(walletService.getWalletById(id));
    }
    
}
