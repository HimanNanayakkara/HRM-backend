package iil.learning.hrm.task.dto;

import iil.learning.hrm.enums.TaskStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskRequestDto {
    private String name;
    private TaskStatus status;
    private LocalDate dueDate;
    private Long projectId;
    private Long assignedEmployeeId;

}
