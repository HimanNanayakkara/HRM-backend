package iil.learning.hrm.task.mapper;

import iil.learning.hrm.entity.Task;
import iil.learning.hrm.task.dto.TaskRequestDto;
import iil.learning.hrm.task.dto.TaskResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "project", ignore = true)
    @Mapping(target = "assignedEmployee", ignore = true)
    Task toEntity(TaskRequestDto dto);

    @Mapping(source = "project.id", target = "projectId")
    @Mapping(source = "assignedEmployee.id", target = "assignedEmployeeId")
    @Mapping(
            target = "projectName",
            expression = "java(task.getProject().getName())"
    )
    @Mapping(
            target = "assignedEmployeeName",
            expression = "java(task.getAssignedEmployee().getFirstName() + \" \" + task.getAssignedEmployee().getLastName())"
    )
    TaskResponseDto toDto(Task task);
}

