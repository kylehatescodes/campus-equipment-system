package edu.cit.sumucad.kyle.campusequipmentloansystem.service;

import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.EquipmentEntity;
//import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.Loan;
import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.LoanEntity;
import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.LoanStatus;
import edu.cit.sumucad.kyle.campusequipmentloansystem.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private EquipmentServiceImpl equipmentService;

    public LoanEntity createLoan(Long equipmentId, String student, LocalDate startDate, LocalDate dueDate) {
        // Get the equipment
        EquipmentEntity equipment = equipmentService.getEquipmentById(equipmentId);

        // Check if equipment is available
        if (!equipment.getAvailability()) {
            throw new IllegalStateException("Equipment '" + equipment.getName() + "' is not available");
        }

        // Check if equipment is currently on loan
        Long activeLoans = loanRepository.countActiveLoansByEquipmentId(equipmentId);
        if (activeLoans > 0) {
            throw new IllegalStateException("Equipment '" + equipment.getName() + "' is currently on loan");
        }

        // Create the loan
        LoanEntity loan = new LoanEntity(equipment, student, startDate, dueDate);

        // Update equipment availability
        equipment.setAvailability(false);
        equipmentService.updateEquipment(equipmentId, equipment);

        return loanRepository.save(loan);
    }

    @Transactional
    public LoanEntity returnLoan(Long loanId) {
        Optional<LoanEntity> optionalLoan = loanRepository.findById(loanId);

        if (optionalLoan.isEmpty()) {
            throw new IllegalArgumentException("Loan with ID " + loanId + " not found");
        }

        LoanEntity loan = optionalLoan.get();

        if (loan.getStatus() == LoanStatus.RETURNED) {
            throw new IllegalStateException("Loan has already been returned");
        }

        // Update loan status
        loan.setReturnDate(LocalDateTime.now());
        loan.setStatus(LoanStatus.RETURNED);

        // Update equipment availability
        EquipmentEntity equipment = loan.getEquipment();
        equipment.setAvailability(true);
        equipmentService.updateEquipment(equipment.getId(), equipment);

        return loanRepository.save(loan);
    }

    public List<EquipmentEntity> getAvailableEquipment() {
        // Get all equipment that is marked as available
        List<EquipmentEntity> availableEquipment = equipmentService.getAvailableEquipment();

        // Filter out equipment that is marked as available but currently on loan
        List<Long> loanedEquipmentIds = loanRepository.findCurrentlyLoanedEquipmentIds();

        return availableEquipment.stream()
                .filter(equipment -> !loanedEquipmentIds.contains(equipment.getId()))
                .toList();
    }

    public List<LoanEntity> getAllLoans() {
        return loanRepository.findAll();
    }

    public Optional<LoanEntity> getLoanById(Long id) {
        return loanRepository.findById(id);
    }

    public List<LoanEntity> getLoansByStudent(String student) {
        return loanRepository.findByStudent(student);
    }

    public List<LoanEntity> getActiveLoans() {
        return loanRepository.findByStatus(LoanStatus.ACTIVE);
    }

    // Scheduled task to update overdue loans daily at midnight
    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void updateOverdueLoans() {
        LocalDate today = LocalDate.now();
        List<LoanEntity> overdueLoans = loanRepository.findByDueDateBeforeAndStatus(today, LoanStatus.ACTIVE);

        for (LoanEntity loan : overdueLoans) {
            loan.setStatus(LoanStatus.OVERDUE);
        }

        loanRepository.saveAll(overdueLoans);
    }
}