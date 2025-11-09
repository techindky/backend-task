package backend.task.repository;

import backend.task.entity.DealerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealerRepository extends JpaRepository<DealerEntity, Long> {
}
