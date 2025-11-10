package backend.task.service.impl;

import backend.task.entity.DealerEntity;
import backend.task.entity.VehicleEntity;
import backend.task.enums.SubscriptionType;
import backend.task.model.VehicleDto;
import backend.task.repository.DealerRepository;
import backend.task.repository.VehicleRepository;
import backend.task.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    private final DealerRepository dealerRepository;

    @Override
    public VehicleDto addVehicle(VehicleDto v) {
        DealerEntity dealer = dealerRepository.findById(v.getDealerId())
                .orElseThrow(() -> new RuntimeException("No dealer exist with given id"));
        VehicleEntity vehicle = new VehicleEntity();
        vehicle.setModel(v.getModel());
        vehicle.setStatus(v.getStatus());
        vehicle.setPrice(v.getPrice());
        vehicle.setDealer(dealer);
        return new VehicleDto(vehicleRepository.save(vehicle));
    }

    @Override
    public List<VehicleDto> getVehicles() {
        return vehicleRepository.findAll().stream().map(VehicleDto::new).toList();
    }

    @Override
    public List<VehicleDto> getVehiclesOfADealer(Long dealerId) {
        return vehicleRepository.findByDealerId(dealerId).stream().map(VehicleDto::new).toList();
    }

    @Override
    public List<VehicleDto> findVehiclesOfPremiumDealers() {
        return vehicleRepository.findByDealer_SubscriptionType(SubscriptionType.PREMIUM)
                .stream().map(VehicleDto::new).toList();
    }

    @Override
    public VehicleDto getVehicleById(Long id) {
        return vehicleRepository.findById(id).map(VehicleDto::new)
                .orElseThrow(() -> new RuntimeException("No Vehicle exist with given id"));
    }

    @Override
    public void removeVehicle(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new RuntimeException("No vehicle found with given id");
        }
        vehicleRepository.deleteById(id);
    }

    @Override
    public VehicleDto updateVehicleDetails(Long id, VehicleDto vehicleDto) {
        VehicleEntity vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle Details not found"));

        if (vehicleDto.getPrice() != null) vehicle.setPrice(vehicleDto.getPrice());
        if (vehicleDto.getModel() != null) vehicle.setModel(vehicleDto.getModel());
        if (vehicleDto.getStatus() != null) vehicle.setStatus(vehicleDto.getStatus());
        if (vehicleDto.getDealerId() != null &&
                !Objects.equals(vehicle.getDealer().getId(), vehicleDto.getDealerId())) {
            DealerEntity dealer = dealerRepository.findById(vehicleDto.getDealerId())
                    .orElseThrow(() -> new RuntimeException("Unable to update dealer details associated with vehicle" +
                            "because no dealer exist with given id"));
            vehicle.setDealer(dealer);
        }

        return new VehicleDto(vehicleRepository.save(vehicle));
    }
}

