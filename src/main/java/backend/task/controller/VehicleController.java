package backend.task.controller;

import backend.task.model.VehicleDto;
import backend.task.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping("/add")
    public ResponseEntity<VehicleDto> addVehicle(@RequestBody VehicleDto vehicleDto) {
        return ResponseEntity.ok(vehicleService.addVehicle(vehicleDto));
    }

    @GetMapping
    public ResponseEntity<List<VehicleDto>> all() {
        return ResponseEntity.ok(vehicleService.getVehicles());
    }

    @GetMapping("/dealer/{dealerId}")
    public ResponseEntity<List<VehicleDto>> getVehiclesByDealer(@PathVariable Long dealerId) {
        return ResponseEntity.ok(vehicleService.getVehiclesOfADealer(dealerId));
    }

    @GetMapping("/premium-dealers")
    public ResponseEntity<List<VehicleDto>> vehiclesOfPremiumDealers() {
        return ResponseEntity.ok(vehicleService.findVehiclesOfPremiumDealers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleDto> getVehicle(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleDto> updateVehicleDetails(@PathVariable Long id, @RequestBody VehicleDto request) {
        return ResponseEntity.ok(vehicleService.updateVehicleDetails(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehicleService.removeVehicle(id);
        return ResponseEntity.noContent().build();
    }
}
