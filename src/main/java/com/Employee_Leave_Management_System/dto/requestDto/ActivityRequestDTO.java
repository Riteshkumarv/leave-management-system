package com.Employee_Leave_Management_System.dto.requestDto;
import com.Employee_Leave_Management_System.enums.ActivityType;
import com.Employee_Leave_Management_System.enums.ActivityStatus;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityRequestDTO {
    private LocalDate date;
    private ActivityType activityType;
    private ActivityStatus status;
    private Long employeeId;
}
