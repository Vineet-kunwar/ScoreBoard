package com.ScoreBoard.ScoreBoard.Dto;

import com.ScoreBoard.ScoreBoard.Entity.Student;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MarkForm {

    private String subjectName;
    private String mark;
    private String maxMark;
    private String feedback;
    private String grade;

    private StudentForm studentForm;

}
