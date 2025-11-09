package backend.task.model;

import backend.task.enums.SubscriptionType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Dealer {
    private String name;
    private String email;
    private SubscriptionType subscriptionType;
}
