package edu.cit.sumucad.kyle.campusequipmentloansystem.repository;


import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.LoanEntity;
import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<LoanEntity, Long> {

    List<LoanEntity> findByStatus(LoanStatus status);

    List<LoanEntity> findByEquipmentIdAndStatus(Long equipmentId, LoanStatus status);

    Optional<LoanEntity> findByIdAndStatus(Long id, LoanStatus status);

    @Query("SELECT l.equipment.id FROM Loan l WHERE l.status = 'ACTIVE'")
    List<Long> findCurrentlyLoanedEquipmentIds();

    @Query("SELECT COUNT(l) FROM Loan l WHERE l.equipment.id = :equipmentId AND l.status = 'ACTIVE'")
    Long countActiveLoansByEquipmentId(@Param("equipmentId") Long equipmentId);

    List<LoanEntity> findByDueDateBeforeAndStatus(LocalDate date, LoanStatus status);

    List<LoanEntity> findByStudent(String student);
}