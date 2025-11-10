package backend.task.service.impl;

import backend.task.entity.DealerEntity;
import backend.task.model.Credentials;
import backend.task.model.DealerDto;
import backend.task.repository.DealerRepository;
import backend.task.security.JwtUtil;
import backend.task.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {

    private final DealerRepository dealerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(DealerRepository dealerRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.dealerRepository = dealerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Map<String, Object> registerDealer(DealerDto dealerDto) {
        if (dealerRepository.existsByUsername(dealerDto.getUsername()) ||
                dealerRepository.existsByEmail(dealerDto.getEmail())) {
            return Map.of("error", "Username or email already exists");
        }
        DealerEntity dealer = new DealerEntity();
        dealer.setUsername(dealerDto.getUsername());
        dealer.setPassword(passwordEncoder.encode(dealerDto.getPassword()));
        dealer.setEmail(dealerDto.getEmail());
        dealer.setName(dealerDto.getName());
        dealer.setSubscriptionType(dealerDto.getSubscriptionType());
        dealerRepository.save(dealer);

        return Map.of(
                "message", "Dealer registered successfully",
                "username", dealer.getUsername(),
                "dealerId", dealer.getId()
        );
    }

    @Override
    public Map<String, Object> loginDealer(Credentials credentials) {
        Optional<DealerEntity> dealerOpt = dealerRepository.findByUsername(credentials.getUsername());
        if (dealerOpt.isEmpty()) {
            return Map.of("error", "Invalid username or password");
        }

        DealerEntity dealer = dealerOpt.get();
        if (!passwordEncoder.matches(credentials.getPassword(), dealer.getPassword())) {
            return Map.of("error", "Invalid username or password");
        }

        String token = jwtUtil.generateToken(dealer.getUsername());
        return Map.of(
                "token", token,
                "dealerId", dealer.getId(),
                "subscriptionType", dealer.getSubscriptionType()
        );
    }
}

