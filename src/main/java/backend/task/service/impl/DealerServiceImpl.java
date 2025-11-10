package backend.task.service.impl;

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
        return null;
    }

    @Override
    public List<DealerDto> getAllDealers() {
        return List.of();
    }

    @Override
    public DealerDto updateDealer(Long id, DealerDto dealerDto) {
        return null;
    }

    @Override
    public void deleteDealer(Long id) {

    }
}

