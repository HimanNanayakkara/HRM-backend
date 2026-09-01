package iil.learning.hrm.project.service;

import iil.learning.hrm.employee.dto.EmployeeResponseDto;
import iil.learning.hrm.employee.mapper.EmployeeMapper;
import iil.learning.hrm.employee.repo.EmployeeRepo;
import iil.learning.hrm.employee.specification.EmployeeSpecification;
import iil.learning.hrm.entity.Employee;
import iil.learning.hrm.entity.Project;
import iil.learning.hrm.enums.ProjectStatus;
import iil.learning.hrm.exception.ResourceNotFoundException;
import iil.learning.hrm.project.dto.ProjectRequestDto;
import iil.learning.hrm.project.dto.ProjectResponseDto;
import iil.learning.hrm.project.mapper.ProjectMapper;
import iil.learning.hrm.project.repo.ProjectRepo;
import iil.learning.hrm.project.specification.ProjectSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {
    private final ProjectRepo projectRepo;
    private final EmployeeRepo employeeRepo;
    private final ProjectMapper projectMapper;
    private final EmployeeMapper employeeMapper;

    public ProjectResponseDto createProject(ProjectRequestDto dto){
        Employee manager = employeeRepo.findById(dto.getManagerId())
                .orElseThrow(() -> new ResourceNotFoundException("Manager not found"));
        Project project = projectMapper.toEntity(dto);
        project.setManager(manager);
        projectRepo.save(project);
        return projectMapper.toDto(project);
    }

    public Page<ProjectResponseDto> getAllProjects(Pageable pageable){
        Page<Project> projectPage = projectRepo.findAll(pageable);
        return projectPage.map(projectMapper::toDto);
    }

    public Page<ProjectResponseDto>searchProjects(String name, Long managerId, ProjectStatus projectStatus, LocalDate startDateBefore, LocalDate endDateBefore,LocalDate startDateAfter, LocalDate endDateAfter, Pageable pageable){
        Specification<Project>specification= (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
        if (name!=null && !name.isBlank()){
            specification=specification.and(ProjectSpecification.nameContains(name));
        }
        if(managerId!=null){
            specification=specification.and(ProjectSpecification.managerIdEquals(managerId));
        }
        if (projectStatus!=null){
            specification=specification.and(ProjectSpecification.projectStatusEquals(projectStatus));
        }
        if (startDateBefore!=null){
            specification=specification.and(ProjectSpecification.startDateBefore(startDateBefore));
        }
        if (startDateAfter!=null){
            specification=specification.and(ProjectSpecification.startDateAfter(startDateAfter));
        }
        if (endDateAfter!=null){
            specification=specification.and(ProjectSpecification.endDateAfter(endDateAfter));
        }
        if (endDateBefore!=null){
            specification=specification.and(ProjectSpecification.endDateBefore(endDateBefore));
        }

        return projectRepo.findAll(specification, pageable).map(projectMapper::toDto);

    }

    public ProjectResponseDto projectById(Long id){
        Project project= projectRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("project id '"+id+"' not found"));
        return projectMapper.toDto(project);
    }

    public ProjectResponseDto updateProject(
            Long id,
            ProjectRequestDto dto){

        Project project = projectRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project id '" + id + "' not found"));

        Employee manager = employeeRepo.findById(dto.getManagerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Manager not found"));

        if (dto.getName() != null) project.setName(dto.getName());
        if (dto.getStartDate() != null) project.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) project.setEndDate(dto.getEndDate());
        if (dto.getProjectStatus() != null) project.setProjectStatus(dto.getProjectStatus());
        if (dto.getManagerId() != null) project.setManager(manager);

        projectRepo.save(project);

        return projectMapper.toDto(project);
    }

    public void deleteProject(Long id){

        Project project = projectRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project id '" + id + "' not found"));
        project.getTeamMembers().clear();
        projectRepo.save(project);
        projectRepo.delete(project);
    }

    public ProjectResponseDto assignEmployeeToProject(
            Long projectId,
            Long employeeId){

        Project project = projectRepo.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"));

        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found"));

        project.getTeamMembers().add(employee);

        projectRepo.save(project);

        return projectMapper.toDto(project);
    }

    public ProjectResponseDto removeEmployeeFromProject(
            Long projectId,
            Long employeeId){

        Project project = projectRepo.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"));

        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found"));

        project.getTeamMembers().remove(employee);

        projectRepo.save(project);

        return projectMapper.toDto(project);
    }


    public List<EmployeeResponseDto> getProjectEmployees(Long projectId) {
        Project project = projectRepo.findById(projectId)
                .orElseThrow(() ->
                        new RuntimeException("Project not found")
                );

        return project.getTeamMembers()
                .stream()
                .map(employeeMapper::toDto)
                .toList();
    }
}
