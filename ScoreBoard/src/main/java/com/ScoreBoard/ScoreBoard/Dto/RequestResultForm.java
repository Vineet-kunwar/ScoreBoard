package com.ScoreBoard.ScoreBoard.Dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestResultForm {

    @NotBlank(message = "rollNumber Required")
    private String rollNumber;
//    @NotBlank(message = "Correct Data-of-Birth")
    @JsonFormat(pattern = "yyyy-mm-dd")
    private LocalDate dateOfBirth;
}
