package edu.cit.sumucad.kyle.campusequipmentloansystem.service;

import edu.cit.sumucad.kyle.campusequipmentloansystem.repository.StudentRepository;
import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getStudentByStudentNo(String studentNo) {
        return studentRepository.findByStudentNo(studentNo);
    }

    public Student createStudent(Student student) {
        // Check if student number already exists
        if (studentRepository.existsByStudentNo(student.getStudentNo())) {
            throw new RuntimeException("Student number already exists: " + student.getStudentNo());
        }

        // Check if email already exists
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists: " + student.getEmail());
        }

        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        // Check if new student number conflicts with existing ones (excluding current student)
        if (!student.getStudentNo().equals(studentDetails.getStudentNo()) &&
                studentRepository.existsByStudentNo(studentDetails.getStudentNo())) {
            throw new RuntimeException("Student number already exists: " + studentDetails.getStudentNo());
        }

        // Check if new email conflicts with existing ones (excluding current student)
        if (!student.getEmail().equals(studentDetails.getEmail()) &&
                studentRepository.existsByEmail(studentDetails.getEmail())) {
            throw new RuntimeException("Email already exists: " + studentDetails.getEmail());
        }

        student.setStudentNo(studentDetails.getStudentNo());
        student.setName(studentDetails.getName());
        student.setEmail(studentDetails.getEmail());

        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        studentRepository.delete(student);
    }

    public List<Student> searchStudents(String keyword) {
        return studentRepository.searchStudents(keyword);
    }

    public List<Student> getStudentsByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    public boolean existsByStudentNo(String studentNo) {
        return studentRepository.existsByStudentNo(studentNo);
    }

    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }
}