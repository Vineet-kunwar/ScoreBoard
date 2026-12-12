package com.ScoreBoard.ScoreBoard.Repository;

import com.ScoreBoard.ScoreBoard.Entity.Mark;
import com.ScoreBoard.ScoreBoard.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarkRepo extends JpaRepository<Mark, Long> {
    List<Mark> findByStudent (Student student);
}
