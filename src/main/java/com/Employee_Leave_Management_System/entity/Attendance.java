package com.Employee_Leave_Management_System.entity;
import com.Employee_Leave_Management_System.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Table(name = "attendance")
@Builder
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private Status status; // PRESENT or ABSENT

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

}

