package backend.task.controller;

import backend.task.entity.DealerEntity;
import backend.task.repository.DealerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dealers")
@RequiredArgsConstructor
public class DealerController {

    private final DealerRepository dealerRepository;

    @PostMapping
    public DealerEntity createDealer(@RequestBody DealerEntity dealer) {
        return dealerRepository.save(dealer);
    }

    @GetMapping
    public List<DealerEntity> getAllDealers() {
        return dealerRepository.findAll();
    }

    @GetMapping("/{id}")
    public DealerEntity getDealerById(@PathVariable Long id) {
        return dealerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dealer not found with id " + id));
    }

    @PutMapping("/{id}")
    public DealerEntity updateDealer(@PathVariable Long id, @RequestBody DealerEntity dealerDetails) {
        DealerEntity dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dealer not found"));

        dealer.setName(dealerDetails.getName());
        dealer.setEmail(dealerDetails.getEmail());
        dealer.setSubscriptionType(dealerDetails.getSubscriptionType());
        return dealerRepository.save(dealer);
    }

    @DeleteMapping("/{id}")
    public void deleteDealer(@PathVariable Long id) {
        dealerRepository.deleteById(id);
    }
}

