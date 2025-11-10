package backend.task.model;

import backend.task.entity.VehicleEntity;
import backend.task.enums.VehicleStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class VehicleDto {
    private String model;
    private Double price;
    private VehicleStatus status;
    private Long dealerId;
    private Long vehicleId;

    public VehicleDto(VehicleEntity vehicle) {
        vehicleId = vehicle.getId();
        model = vehicle.getModel();
        price = vehicle.getPrice();
        status = vehicle.getStatus();
        dealerId = vehicle.getDealer().getId();
    }
}
