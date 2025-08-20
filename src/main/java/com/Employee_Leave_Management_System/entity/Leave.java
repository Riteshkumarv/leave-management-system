package com.Employee_Leave_Management_System.entity;
import com.Employee_Leave_Management_System.enums.LeaveStatus;
import com.Employee_Leave_Management_System.enums.LeaveType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Table(name = "leave_requests")
@Builder
public class Leave {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;


    @Enumerated(EnumType.STRING)
    private LeaveType leaveType;

    @Enumerated(EnumType.STRING)
    private LeaveStatus leaveStatus; // PENDING, APPROVED, REJECTED, CANCELLED

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
}

