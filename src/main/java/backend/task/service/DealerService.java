package backend.task.service;

import backend.task.model.DealerDto;

import java.util.List;

public interface DealerService {
    DealerDto getDealerById(Long id);
    List<DealerDto> getAllDealers();
    DealerDto updateDealer(Long id, DealerDto dealerDto);
    void deleteDealer(Long id);
    void upgradeDealerAccount(Long id);
}

