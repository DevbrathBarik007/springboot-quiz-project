package com.springboot.projectquiz.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "Question cannot be empty")
    private String question;
    @NotBlank(message = "Option1 cannot be empty")
    private String option1;
    @NotBlank(message = "Option2 cannot be empty")
    private String option2;
    @NotBlank(message = "Option3 cannot be empty")
    private String option3;
    @NotBlank(message = "Option4 cannot be empty")
    private String option4;
    @NotBlank(message = "Correct Answer cannot be empty")
    private String correct_answer;
    @NotBlank(message = "Level cannot be empty")
    private String level;
    @NotBlank(message = "Category cannot be empty")
    private String category;

}

