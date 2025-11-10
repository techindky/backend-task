package backend.task.service.impl;

import backend.task.entity.DealerEntity;
import backend.task.enums.SubscriptionType;
import backend.task.model.DealerDto;
import backend.task.repository.DealerRepository;
import backend.task.service.DealerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DealerServiceImpl implements DealerService {

    private final DealerRepository dealerRepository;

    @Override
    public DealerDto getDealerById(Long id) {
        return dealerRepository.findById(id).map(DealerDto::new)
                .orElseThrow(() -> new RuntimeException("No dealer found with given id"));
    }

    @Override
    public List<DealerDto> getAllDealers() {
        return dealerRepository.findAll().stream().map(DealerDto::new).toList();
    }

    @Override
    public DealerDto updateDealer(Long id, DealerDto dealerDto) {
        DealerEntity dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No dealer found with given id"));

        if (dealerDto.getName() != null) dealer.setName(dealerDto.getName());
        if (dealerDto.getEmail() != null) dealer.setEmail(dealerDto.getEmail());

        return new DealerDto(dealerRepository.save(dealer));
    }

    @Override
    public void deleteDealer(Long id) {
        dealerRepository.deleteById(id);
    }

    @Override
    public void upgradeDealerAccount(Long id) {
        DealerEntity dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No dealer found with given id"));

        dealer.setSubscriptionType(SubscriptionType.PREMIUM);

        dealerRepository.save(dealer);
    }
}

