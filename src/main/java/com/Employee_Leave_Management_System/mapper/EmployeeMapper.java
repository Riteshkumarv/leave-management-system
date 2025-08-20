package com.Employee_Leave_Management_System.mapper;

import com.Employee_Leave_Management_System.dto.requestDto.EmployeeRequestDTO;
import com.Employee_Leave_Management_System.dto.responseDto.EmployeeResponseDTO;
import com.Employee_Leave_Management_System.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    // Request -> Entity
    public Employee toEntity(EmployeeRequestDTO dto) {
        return Employee.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .leaveBalance(3) // default
                .build();
    }

    // Entity -> Response
    public EmployeeResponseDTO toResponse(Employee employee) {
        return EmployeeResponseDTO.builder()
                .id(employee.getId())
                .name(employee.getName())
                .email(employee.getEmail())
                .leaveBalance(employee.getLeaveBalance())
                .build();
    }
}

