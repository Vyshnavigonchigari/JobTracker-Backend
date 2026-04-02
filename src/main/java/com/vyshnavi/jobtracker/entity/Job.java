package com.vyshnavi.jobtracker.entity;

import com.vyshnavi.jobtracker.enums.JobStatus;
import com.vyshnavi.jobtracker.enums.WorkMode;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor


public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String company;
    private String role;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    private LocalDate dateApplied;

    private String location;

    @Enumerated(EnumType.STRING)
    private WorkMode workMode;

    private String techStack;

    @Column(length = 1000)
    private String description;
}
