package backend.task.service;

import backend.task.model.Dealer;

import java.util.List;

public interface DealerService {
    Dealer createDealer(Dealer dealer);
    Dealer getDealerById(Long id);
    List<Dealer> getAllDealers();
    Dealer updateDealer(Long id, Dealer dealerDetails);
    void deleteDealer(Long id);
}

