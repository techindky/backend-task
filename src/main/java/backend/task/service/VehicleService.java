package backend.task.service;

import backend.task.model.VehicleDto;

import java.util.List;

public interface VehicleService {
    VehicleDto addVehicle(VehicleDto v);

    List<VehicleDto> getVehicles();

    List<VehicleDto> getVehiclesOfADealer(Long dealerId);

    List<VehicleDto> findVehiclesOfPremiumDealers();

    VehicleDto getVehicleById(Long id);

    void removeVehicle(Long id);

    VehicleDto updateVehicleDetails(Long id, VehicleDto vehicleDto);
}
