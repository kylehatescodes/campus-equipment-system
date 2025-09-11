package edu.cit.sumucad.kyle.campusequipmentloansystem.controller;

import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.EquipmentEntity;
import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.LoanEntity;
import edu.cit.sumucad.kyle.campusequipmentloansystem.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LoanController {

    @Autowired
    private LoanService loanService;

    // POST /api/loans → create loan
    @PostMapping("/loans")
    public ResponseEntity<?> createLoan(
            @RequestParam Long equipmentId,
            @RequestParam String student,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate) {

        try {
            LoanEntity loan = loanService.createLoan(equipmentId, student, startDate, dueDate);
            return ResponseEntity.ok(loan);
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error creating loan: " + e.getMessage());
        }
    }

    // POST /api/loans/{id}/return → return loan
    @PostMapping("/loans/{id}/return")
    public ResponseEntity<?> returnLoan(@PathVariable Long id) {
        try {
            LoanEntity returnedLoan = loanService.returnLoan(id);
            return ResponseEntity.ok(returnedLoan);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error returning loan: " + e.getMessage());
        }
    }

    // GET /api/equipment/available → list available equipment
    @GetMapping("/equipment/available")
    public ResponseEntity<List<EquipmentEntity>> getAvailableEquipment() {
        List<EquipmentEntity> availableEquipment = loanService.getAvailableEquipment();
        return ResponseEntity.ok(availableEquipment);
    }

    // Additional endpoints for convenience
    @GetMapping("/loans")
    public ResponseEntity<List<LoanEntity>> getAllLoans() {
        List<LoanEntity> loans = loanService.getAllLoans();
        return ResponseEntity.ok(loans);
    }

    @GetMapping("/loans/{id}")
    public ResponseEntity<LoanEntity> getLoanById(@PathVariable Long id) {
        Optional<LoanEntity> loan = loanService.getLoanById(id);
        return loan.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/loans/student/{student}")
    public ResponseEntity<List<LoanEntity>> getLoansByStudent(@PathVariable String student) {
        List<LoanEntity> loans = loanService.getLoansByStudent(student);
        return ResponseEntity.ok(loans);
    }

    @GetMapping("/loans/active")
    public ResponseEntity<List<LoanEntity>> getActiveLoans() {
        List<LoanEntity> activeLoans = loanService.getActiveLoans();
        return ResponseEntity.ok(activeLoans);
    }
}