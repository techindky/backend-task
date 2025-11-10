package backend.task.service;

import backend.task.model.Credentials;
import backend.task.model.DealerDto;

import java.util.Map;

public interface AuthService {
    Map<String, Object> registerDealer(DealerDto dealer);

    Map<String, Object> loginDealer(Credentials credentials);
}
