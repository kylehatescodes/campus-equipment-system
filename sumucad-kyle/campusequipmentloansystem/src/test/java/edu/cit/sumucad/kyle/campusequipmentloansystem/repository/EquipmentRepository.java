package edu.cit.sumucad.kyle.campusequipmentloansystem.repository;

import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.EquipmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EquipmentRepository extends JpaRepository<EquipmentEntity, Long> {

    boolean existsBySerialNumber(String serialNumber);

    boolean existsBySerialNumberAndIdNot(String serialNumber, Long id);

    List<EquipmentEntity> findByType(String type);

    List<EquipmentEntity> findByAvailability(Boolean availability);

    List<EquipmentEntity> findByNameContainingIgnoreCase(String name);

    Optional<EquipmentEntity> findBySerialNumber(String serialNumber);
}