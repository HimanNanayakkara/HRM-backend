package iil.learning.hrm.project.dto;

import iil.learning.hrm.enums.ProjectStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProjectRequestDto {
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private ProjectStatus projectStatus;
    private Long managerId;
}
