package backend.task.model;

import backend.task.entity.VehicleEntity;
import backend.task.enums.VehicleStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleDto {
    private String model;
    private Double price;
    private VehicleStatus status;
    private Long dealerId;

    public VehicleDto(VehicleEntity vehicle) {
        model = vehicle.getModel();
        price = vehicle.getPrice();
        status = vehicle.getStatus();
        dealerId = vehicle.getId();
    }
}
