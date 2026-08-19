package iil.learning.hrm.project.mapper;

import iil.learning.hrm.entity.Project;
import iil.learning.hrm.project.dto.ProjectRequestDto;
import iil.learning.hrm.project.dto.ProjectResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "manager", ignore = true)
    @Mapping(target = "teamMembers", ignore = true)
    Project toEntity(ProjectRequestDto dto);

    @Mapping(source = "manager.id", target = "managerId")
    @Mapping(
            expression = "java(project.getManager().getFirstName() + \" \" + project.getManager().getLastName())",
            target = "managerName"
    )
    ProjectResponseDto toDto(Project project);
}
