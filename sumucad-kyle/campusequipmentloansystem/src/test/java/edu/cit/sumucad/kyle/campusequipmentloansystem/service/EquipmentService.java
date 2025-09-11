package edu.cit.sumucad.kyle.campusequipmentloansystem.service;


import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.EquipmentEntity;

import java.util.List;

public interface EquipmentService {

    List<EquipmentEntity> getAllEquipment();

    EquipmentEntity getEquipmentById(Long id);

    EquipmentEntity createEquipment(EquipmentEntity equipment);

    EquipmentEntity updateEquipment(Long id, EquipmentEntity equipment);

    void deleteEquipment(Long id);

    List<EquipmentEntity> getEquipmentByType(String type);

    List<EquipmentEntity> getAvailableEquipment();

    List<EquipmentEntity> searchEquipmentByName(String name);

    boolean existsBySerialNumber(String serialNumber);
}