package com.Employee_Leave_Management_System.dto.requestDto;
import com.Employee_Leave_Management_System.enums.LeaveType;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveRequestDTO {
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveType leaveType;
    private Long employeeId;
}
