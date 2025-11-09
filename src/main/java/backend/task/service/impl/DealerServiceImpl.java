package backend.task.service.impl;


import backend.task.model.Dealer;
import backend.task.service.DealerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DealerServiceImpl implements DealerService {
    
    @Override
    public Dealer createDealer(Dealer dealer) {
        return null;
    }

    @Override
    public Dealer getDealerById(Long id) {
        return null;
    }

    @Override
    public List<Dealer> getAllDealers() {
        return List.of();
    }

    @Override
    public Dealer updateDealer(Long id, Dealer dealerDetails) {
        return null;
    }

    @Override
    public void deleteDealer(Long id) {

    }
}
