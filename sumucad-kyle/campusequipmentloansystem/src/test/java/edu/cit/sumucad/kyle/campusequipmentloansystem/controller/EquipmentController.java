package edu.cit.sumucad.kyle.campusequipmentloansystem.controller;

import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.EquipmentEntity;
import edu.cit.sumucad.kyle.campusequipmentloansystem.service.EquipmentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
@CrossOrigin(origins = "*")
public class EquipmentController {

    private final EquipmentServiceImpl equipmentService;

    @Autowired
    public EquipmentController(EquipmentServiceImpl equipmentService) {
        this.equipmentService = equipmentService;
    }

    @GetMapping
    public ResponseEntity<List<EquipmentEntity>> getAllEquipment() {
        List<EquipmentEntity> equipmentList = equipmentService.getAllEquipment();
        return ResponseEntity.ok(equipmentList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipmentEntity> getEquipmentById(@PathVariable Long id) {
        EquipmentEntity equipment = equipmentService.getEquipmentById(id);
        return ResponseEntity.ok(equipment);
    }

    @PostMapping
    public ResponseEntity<EquipmentEntity> createEquipment(@RequestBody EquipmentEntity equipment) {
        EquipmentEntity createdEquipment = equipmentService.createEquipment(equipment);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEquipment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipmentEntity> updateEquipment(@PathVariable Long id, @RequestBody EquipmentEntity equipment) {
        EquipmentEntity updatedEquipment = equipmentService.updateEquipment(id, equipment);
        return ResponseEntity.ok(updatedEquipment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipment(@PathVariable Long id) {
        equipmentService.deleteEquipment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<EquipmentEntity>> getEquipmentByType(@PathVariable String type) {
        List<EquipmentEntity> equipmentList = equipmentService.getEquipmentByType(type);
        return ResponseEntity.ok(equipmentList);
    }

    @GetMapping("/available")
    public ResponseEntity<List<EquipmentEntity>> getAvailableEquipment() {
        List<EquipmentEntity> availableEquipment = equipmentService.getAvailableEquipment();
        return ResponseEntity.ok(availableEquipment);
    }

    @GetMapping("/search")
    public ResponseEntity<List<EquipmentEntity>> searchEquipmentByName(@RequestParam String name) {
        List<EquipmentEntity> equipmentList = equipmentService.searchEquipmentByName(name);
        return ResponseEntity.ok(equipmentList);
    }

    @GetMapping("/exists/serial/{serialNumber}")
    public ResponseEntity<Boolean> checkSerialNumberExists(@PathVariable String serialNumber) {
        boolean exists = equipmentService.existsBySerialNumber(serialNumber);
        return ResponseEntity.ok(exists);
    }
}