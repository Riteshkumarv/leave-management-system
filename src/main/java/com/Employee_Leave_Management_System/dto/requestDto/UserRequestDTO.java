package com.Employee_Leave_Management_System.dto.requestDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO {
    private String username;
    private String password; // only for request
    private Long roleId;
    private Long employeeId;
}

