package com.ScoreBoard.ScoreBoard.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Score_view_Student")

public class Student {
    @Id
    private String id;
    private String name;
    private String rollNumber;
    private String email;
    @Column(length = 1000)
    private String address;
    private String schoolName;
    private String photoName;
    private String standard;
    private LocalDate dateOfBirth;
    private String fatherName;
    private String motherName;
    private String gender;


    //table field according to project
    //mapping
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true )
    private List<Mark> mark = new ArrayList<>();
}
