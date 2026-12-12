package com.ScoreBoard.ScoreBoard.Dto;

import com.ScoreBoard.ScoreBoard.Entity.Mark;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.validator.constraints.Length;
import org.w3c.dom.stylesheets.LinkStyle;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentForm {

    @NotBlank(message = "name is required !")
    private String name;
    @NotBlank(message = "roll not not blank")
    private String rollNumber;
    @NotBlank(message = "Email required ")
    @Email(message = "email should contain its property")
    private String email;
    @Column(length = 10)
    @NotBlank(message = "address will not blank")
    private String address;
    @NotBlank(message = "schoolName is required")
    private String schoolName;
    private String photoName;
    @NotBlank(message = "Standard is required ")
    private String standard;
//    @NotBlank(message = " DateBirth is Required !")
    @JsonFormat(pattern = "dd-mm-yyyy")
    private LocalDate dateOfBirth;
    @NotBlank(message = "father name required")
    private String fatherName;
    @NotBlank(message = "Mother name required")
    private String motherName;
    @NotBlank(message = "gender required !")
    private String gender;

    private List<MarkForm> mark = new ArrayList<>();

}
