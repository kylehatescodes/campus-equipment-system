package edu.cit.sumucad.kyle.campusequipmentloansystem.dto;

import java.time.LocalDate;

public class CreateLoanRequest {
    private Long equipmentId;
    private String student;
    private LocalDate startDate;
    private LocalDate dueDate;

    // Getters and Setters
    public Long getEquipmentId() { return equipmentId; }
    public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }

    public String getStudent() { return student; }
    public void setStudent(String student) { this.student = student; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}