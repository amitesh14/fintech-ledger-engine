package fintech_ledger_engine.fintech_ledger.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import fintech_ledger_engine.fintech_ledger.dto.CreateUserRequest;
import fintech_ledger_engine.fintech_ledger.dto.UserResponse;
import fintech_ledger_engine.fintech_ledger.entity.User;
import fintech_ledger_engine.fintech_ledger.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService {
        private final UserRepository userRepository;
        private UserResponse toResponse(User user){
            return new UserResponse(user.getId(),user.getFullName(),user.getEmail(),user.getRole(),user.getCreatedAt());
        }
        public UserResponse createUser(CreateUserRequest request){
            String email=request.email().trim().toLowerCase();
            if(userRepository.existsByEmail(email))
              throw new  ResponseStatusException (HttpStatus.CONFLICT, "Email already registered");
            
            User user=new User();
            user.setFullName(request.fullName());
            user.setEmail(email);
            user.setPasswordHash(request.password());
            User savedUser=userRepository.save(user);
          return toResponse(savedUser);
        }
        public UserResponse getUserById(Long id){
           User user= userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
           return toResponse(user);
        }
}
