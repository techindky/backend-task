package backend.task.repository;

import backend.task.entity.VehicleEntity;
import backend.task.enums.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<VehicleEntity, Long> {
    List<VehicleEntity> findByDealerId(Long dealerId);

    List<VehicleEntity> findByDealer_SubscriptionType(SubscriptionType subscriptionType);
}
