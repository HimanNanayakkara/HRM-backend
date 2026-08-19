package iil.learning.hrm.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;
@Data
public class EmployeeRequestDto {
    @NotBlank(message = "First name cannot be empty")
    private String firstName;
    @NotBlank(message = "Last name cannot be empty")
    private String lastName;
    @Email(message = "Invalid Email Format")
    @NotBlank(message = "Email cannot be empty")
    private String email;
    private String phone;
    private Integer salary;
    private LocalDate hireDate;
    private LocalDate dateOfBirth;
    private Long departmentId;
    private Long jobId;
}
