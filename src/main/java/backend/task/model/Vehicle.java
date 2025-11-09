package backend.task.model;

import backend.task.enums.VehicleStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Vehicle {
    private String model;
    private Double price;
    private VehicleStatus status;
    private Dealer dealer;
}
