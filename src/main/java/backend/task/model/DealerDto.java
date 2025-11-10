package backend.task.model;

import backend.task.entity.DealerEntity;
import backend.task.enums.SubscriptionType;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DealerDto extends Credentials{
    private Long dealerId;
    private String name;
    private String email;
    private SubscriptionType subscriptionType;

    public DealerDto(DealerEntity dealer) {
        dealerId = dealer.getId();
        name = dealer.getName();
        email = dealer.getEmail();
        subscriptionType = dealer.getSubscriptionType();
        setUsername(dealer.getUsername());
    }
}
