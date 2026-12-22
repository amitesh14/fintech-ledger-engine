package fintech_ledger_engine.fintech_ledger.service;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import fintech_ledger_engine.fintech_ledger.dto.CreateWalletRequest;
import fintech_ledger_engine.fintech_ledger.dto.WalletResponse;
import fintech_ledger_engine.fintech_ledger.entity.User;
import fintech_ledger_engine.fintech_ledger.entity.Wallet;
import fintech_ledger_engine.fintech_ledger.repository.UserRepository;
import fintech_ledger_engine.fintech_ledger.repository.WalletRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class WalletService {
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private WalletResponse toResponse(Wallet wallet){
            return new WalletResponse(wallet.getId(),wallet.getUser().getId(),wallet.getCurrency(),wallet.getBalance(),wallet.getCreatedAt(),wallet.getUpdatedAt());
        }
    public WalletResponse createWallet(CreateWalletRequest request){
        String currency="INR";
        if(request.currency()!=null&&!request.currency().isBlank())
            currency=request.currency().trim().toUpperCase();
        Optional<User> user=userRepository.findById(request.userId());
        if(user.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found");

        }
        Optional<Wallet> walletList= walletRepository.findByUserIdAndCurrency(request.userId(), currency);
        if(walletList.isPresent())
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Wallet alreary present");

        Wallet wallet=new Wallet();
        wallet.setUser(user.get());
        wallet.setCurrency(currency);
        Wallet savedWallet=walletRepository.save(wallet);

        return toResponse(savedWallet);

    }
    public WalletResponse getWalletById(Long id){
           Wallet wallet= walletRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Wallet not found"));
           return toResponse(wallet);
        }

}
