package iil.learning.hrm.task.controller;

import iil.learning.hrm.enums.TaskStatus;
import iil.learning.hrm.task.dto.TaskRequestDto;
import iil.learning.hrm.task.dto.TaskResponseDto;
import iil.learning.hrm.task.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
    public TaskResponseDto createTask(
            @RequestBody TaskRequestDto dto) {

        return service.createTask(dto);
    }

    @GetMapping
    public Page<TaskResponseDto> getAllTasks(
            @PageableDefault(size = 5)
            Pageable pageable) {

        return service.getAllTasks(pageable);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
    public ResponseEntity<Page<TaskResponseDto>>searchTasks(
            @RequestParam(required = false) String name,
            @RequestParam(required = false)Long projectId,
            @RequestParam(required = false)Long assignedEmployeeId,
            @RequestParam(required = false)TaskStatus taskStatus,
            @RequestParam(required = false)LocalDate createdAtBefore,
            @RequestParam(required = false)LocalDate dueDateBefore,
            @RequestParam(required = false)LocalDate createdAtAfter,
            @RequestParam(required = false)LocalDate dueDateAfter,
            @PageableDefault(size = 5) Pageable pageable){
                return ResponseEntity.ok(service.searchTasks(name,projectId,assignedEmployeeId,taskStatus,createdAtBefore,dueDateBefore,createdAtAfter,dueDateAfter,pageable));
    }



    @PreAuthorize("@taskSecurityService.isTaskOwner(#id)")
    @GetMapping("/{id}")
    public TaskResponseDto getTaskById(
            @PathVariable Long id) {

        return service.taskById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")    public TaskResponseDto updateTask(
            @PathVariable Long id,
            @RequestBody TaskRequestDto dto) {

        return service.updateTask(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")    public void deleteTask(
            @PathVariable Long id) {

        service.deleteTask(id);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("@taskSecurityService.isTaskOwner(#id)")
    public TaskResponseDto updateTaskStatus(
            @PathVariable Long id,
            @RequestParam TaskStatus status) {

        return service.updateTaskStatus(
                id,
                status
        );
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('EMPLOYEE') or hasRole('MANAGER') or hasRole('HR')")
    public Page<TaskResponseDto> getMyTasks(@PageableDefault(size = 5) Pageable pageable){
        return service.getMyTasks(pageable);
    }
}