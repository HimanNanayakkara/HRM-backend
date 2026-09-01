package iil.learning.hrm.project.controller;

import iil.learning.hrm.employee.dto.EmployeeResponseDto;
import iil.learning.hrm.enums.ProjectStatus;
import iil.learning.hrm.project.dto.ProjectRequestDto;
import iil.learning.hrm.project.dto.ProjectResponseDto;
import iil.learning.hrm.project.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public ProjectResponseDto createProject(
            @RequestBody ProjectRequestDto dto) {

        return service.createProject(dto);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public Page<ProjectResponseDto> getAllProjects(
            @PageableDefault(size = 5) Pageable pageable) {

        return service.getAllProjects(pageable);
    }

    @GetMapping("search")
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
    public ResponseEntity<Page<ProjectResponseDto>>searchProjects(
            @RequestParam(required = false)String name,
            @RequestParam(required = false)Long managerId,
            @RequestParam(required = false)ProjectStatus projectStatus,
            @RequestParam(required = false)LocalDate startDateBefore,
            @RequestParam(required = false)LocalDate endDateBefore,
            @RequestParam(required = false)LocalDate startDateAfter,
            @RequestParam(required = false)LocalDate endDateAfter,
            @PageableDefault(size = 5) Pageable pageable
            ){
        return ResponseEntity.ok(service.searchProjects(name,managerId,projectStatus,startDateBefore,endDateBefore,startDateAfter,endDateAfter,pageable));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('HR')or @projectSecurityService.isManager(#id)")

    public ProjectResponseDto getProjectById(
            @PathVariable Long id) {

        return service.projectById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or @projectSecurityService.isManager(#id)")
    public ProjectResponseDto updateProject(
            @PathVariable Long id,
            @RequestBody ProjectRequestDto dto) {

        return service.updateProject(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or @projectSecurityService.isManager(#id)")
    public void deleteProject(
            @PathVariable Long id) {

        service.deleteProject(id);
    }

    @PostMapping("/{projectId}/employees/{employeeId}")
    @PreAuthorize("hasRole('ADMIN') or @projectSecurityService.isManager(#projectId)")
    public ProjectResponseDto assignEmployeeToProject(
            @PathVariable Long projectId,
            @PathVariable Long employeeId) {

        return service.assignEmployeeToProject(
                projectId,
                employeeId
        );
    }

    @DeleteMapping("/{projectId}/employees/{employeeId}")
    @PreAuthorize("hasRole('ADMIN') or @projectSecurityService.isManager(#projectId)")
    public ProjectResponseDto removeEmployeeFromProject(
            @PathVariable Long projectId,
            @PathVariable Long employeeId) {

        return service.removeEmployeeFromProject(
                projectId,
                employeeId
        );
    }

    @GetMapping("/{projectId}/employees")
    @PreAuthorize(
            "hasRole('ADMIN') or hasRole('HR') or @projectSecurityService.isManager(#projectId)"
    )
    public List<EmployeeResponseDto> getProjectEmployees(
            @PathVariable Long projectId
    ) {
        return service.getProjectEmployees(projectId);
    }
}