package iil.learning.hrm.task.dto;

import iil.learning.hrm.enums.TaskStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskResponseDto {
    private String name;
    private TaskStatus status;
    private LocalDate dueDate;
    private LocalDate createdAt;
    private Long projectId;
    private String projectName;
    private Long assignedEmployeeId;
    private String assignedEmployeeName;
}
