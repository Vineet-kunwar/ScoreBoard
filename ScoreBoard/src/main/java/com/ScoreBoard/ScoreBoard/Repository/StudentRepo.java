package com.ScoreBoard.ScoreBoard.Repository;

import com.ScoreBoard.ScoreBoard.Entity.Student;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
//@EnableJpaRepositories
public interface StudentRepo extends JpaRepository<Student, String > {

    Optional<Student> findByName(String name);
    Optional<Student> findByEmail(String email);
    Optional<Student> findByNameAndFatherName(String name, String fatherName);

    //important
    Optional<Student> findByRollNumber(String rollNumber);
    Optional<Student> findByRollNumberAndDateOfBirth(String rollNumber, @NotBlank(message = "Correct Data-of-Birth") LocalDate dateOfBirth );

}
