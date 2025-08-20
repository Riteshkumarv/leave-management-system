package com.Employee_Leave_Management_System.dto.responseDto;
import com.Employee_Leave_Management_System.enums.LeaveStatus;
import com.Employee_Leave_Management_System.enums.LeaveType;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveResponseDTO {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveType leaveType;
    private LeaveStatus leaveStatus;
    private Long employeeId;
}

