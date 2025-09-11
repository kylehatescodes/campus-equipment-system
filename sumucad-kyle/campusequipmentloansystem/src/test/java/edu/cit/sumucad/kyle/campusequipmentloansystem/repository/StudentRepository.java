package edu.cit.sumucad.kyle.campusequipmentloansystem.repository;

import edu.cit.sumucad.kyle.campusequipmentloansystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentNo(String studentNo);

    Optional<Student> findByEmail(String email);

    List<Student> findByNameContainingIgnoreCase(String name);

    boolean existsByStudentNo(String studentNo);

    boolean existsByEmail(String email);

    @Query("SELECT s FROM Student s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR s.studentNo LIKE %:keyword%")
    List<Student> searchStudents(@Param("keyword") String keyword);
}