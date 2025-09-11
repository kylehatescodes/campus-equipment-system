package edu.cit.sumucad.kyle.campusequipmentloansystem.service;

import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.EquipmentEntity;
//import edu.cit.sumucad.kyle.campusequipmentloansystem.service.EquipmentService;
import edu.cit.sumucad.kyle.campusequipmentloansystem.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipmentServiceImpl implements EquipmentService {

    private final EquipmentRepository equipmentRepository;

    @Autowired
    public EquipmentServiceImpl(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public List<EquipmentEntity> getAllEquipment() {
        return equipmentRepository.findAll();
    }

    @Override
    public EquipmentEntity getEquipmentById(Long id) {
        Optional<EquipmentEntity> equipment = equipmentRepository.findById(id);
        return equipment.orElseThrow(() ->
                new RuntimeException("Equipment not found with id: " + id));
    }

    @Override
    public EquipmentEntity createEquipment(EquipmentEntity equipment) {
        // Check if serial number already exists
        if (equipmentRepository.existsBySerialNumber(equipment.getSerialNumber())) {
            throw new RuntimeException("Equipment with serial number " +
                    equipment.getSerialNumber() + " already exists");
        }

        // Ensure availability is set (default to true if null)
        if (equipment.getAvailability() == null) {
            equipment.setAvailability(true);
        }

        return equipmentRepository.save(equipment);
    }

    @Override
    public EquipmentEntity updateEquipment(Long id, EquipmentEntity equipmentDetails) {
        EquipmentEntity equipment = getEquipmentById(id);

        // Check if new serial number conflicts with other equipment
        if (!equipment.getSerialNumber().equals(equipmentDetails.getSerialNumber()) &&
                equipmentRepository.existsBySerialNumberAndIdNot(equipmentDetails.getSerialNumber(), id)) {
            throw new RuntimeException("Serial number " +
                    equipmentDetails.getSerialNumber() + " already exists for another equipment");
        }

        equipment.setName(equipmentDetails.getName());
        equipment.setType(equipmentDetails.getType());
        equipment.setSerialNumber(equipmentDetails.getSerialNumber());
        equipment.setAvailability(equipmentDetails.getAvailability());

        return equipmentRepository.save(equipment);
    }

    @Override
    public void deleteEquipment(Long id) {
        EquipmentEntity equipment = getEquipmentById(id);
        equipmentRepository.delete(equipment);
    }

    @Override
    public List<EquipmentEntity> getEquipmentByType(String type) {
        return equipmentRepository.findByType(type);
    }

    @Override
    public List<EquipmentEntity> getAvailableEquipment() {
        return equipmentRepository.findByAvailability(true);
    }

    @Override
    public List<EquipmentEntity> searchEquipmentByName(String name) {
        return equipmentRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public boolean existsBySerialNumber(String serialNumber) {
        return equipmentRepository.existsBySerialNumber(serialNumber);
    }
}