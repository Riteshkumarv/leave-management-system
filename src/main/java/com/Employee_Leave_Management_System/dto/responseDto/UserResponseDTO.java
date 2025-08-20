package com.Employee_Leave_Management_System.dto.responseDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {
    private Long id;
    private String username;
    private String roleName;
    private Long employeeId;
}

