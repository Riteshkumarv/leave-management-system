package com.Employee_Leave_Management_System.entity;

import com.Employee_Leave_Management_System.enums.ActivityStatus;
import com.Employee_Leave_Management_System.enums.ActivityType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name = "activity",
        uniqueConstraints = @UniqueConstraint(columnNames = {"employee_id", "date", "activityType"})
)
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private ActivityType activityType;

    @Enumerated(EnumType.STRING)
    private ActivityStatus status;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

}
