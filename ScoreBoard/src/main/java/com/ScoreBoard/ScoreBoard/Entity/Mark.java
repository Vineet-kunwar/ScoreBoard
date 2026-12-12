package com.ScoreBoard.ScoreBoard.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "Score_view_Marks")
public class Mark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String subjectName;
    private String mark;
    private String maxMark;
    private String feedback;
    private String grade;


    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

}
