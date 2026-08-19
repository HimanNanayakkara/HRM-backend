package iil.learning.hrm.project.dto;

import iil.learning.hrm.enums.ProjectStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProjectResponseDto {
    private Long id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private ProjectStatus projectStatus;
    private Long managerId;
    private String managerName;

}
