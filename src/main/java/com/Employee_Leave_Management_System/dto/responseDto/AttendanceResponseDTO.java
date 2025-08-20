package com.Employee_Leave_Management_System.dto.responseDto;
import com.Employee_Leave_Management_System.enums.Status;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceResponseDTO {
    private Long id;
    private LocalDate date;
    private Status status;
    private Long employeeId;
}
