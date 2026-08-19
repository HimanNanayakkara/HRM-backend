package iil.learning.hrm.employee.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Integer salary;
    private LocalDate hireDate;
    private LocalDate dateOfBirth;
    private String departmentName;
    private String jobTitle;
}
