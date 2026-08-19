package iil.learning.hrm.task.service;

import iil.learning.hrm.auth.security.CurrentUserService;
import iil.learning.hrm.employee.repo.EmployeeRepo;
import iil.learning.hrm.entity.Employee;
import iil.learning.hrm.entity.Project;
import iil.learning.hrm.entity.Task;
import iil.learning.hrm.entity.Task;
import iil.learning.hrm.enums.ProjectStatus;
import iil.learning.hrm.enums.TaskStatus;
import iil.learning.hrm.exception.ResourceNotFoundException;
import iil.learning.hrm.project.dto.ProjectResponseDto;
import iil.learning.hrm.project.repo.ProjectRepo;
import iil.learning.hrm.project.specification.ProjectSpecification;
import iil.learning.hrm.task.dto.TaskRequestDto;
import iil.learning.hrm.task.dto.TaskResponseDto;
import iil.learning.hrm.task.mapper.TaskMapper;
import iil.learning.hrm.task.repo.TaskRepo;
import iil.learning.hrm.task.specification.TaskSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepo taskRepo;
    private final ProjectRepo projectRepo;
    private final EmployeeRepo employeeRepo;
    private final TaskMapper taskMapper;
    private final CurrentUserService currentUserService;

    public TaskResponseDto createTask(TaskRequestDto dto) {

        Project project = projectRepo.findById(dto.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"));

        Employee employee = employeeRepo.findById(
                        dto.getAssignedEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found"));

        if (!project.getTeamMembers().contains(employee)) {
            throw new IllegalStateException(
                    "Employee is not assigned to this proect");
        }

        Task task = taskMapper.toEntity(dto);

        task.setProject(project);
        task.setAssignedEmployee(employee);

        taskRepo.save(task);

        return taskMapper.toDto(task);
    }

    public Page<TaskResponseDto> getAllTasks(
            Pageable pageable) {

        Page<Task> taskPage =
                taskRepo.findAll(pageable);

        return taskPage.map(taskMapper::toDto);
    }

    public Page<TaskResponseDto>searchTasks(String name, Long projectId, Long assignedEmployeeId, TaskStatus taskStatus, LocalDate createdAtBefore, LocalDate dueDateBefore, LocalDate createdAtAfter, LocalDate dueDateAfter, Pageable pageable){
        Specification<Task> specification=Specification.where((Specification<Task>)null);
        if (name!=null && !name.isBlank()){
            specification=specification.and(TaskSpecification.nameContains(name));
        }
        if(projectId!=null){
            specification=specification.and(TaskSpecification.projectIdEquals(projectId));
        }
        if (assignedEmployeeId!=null){
            specification=specification.and(TaskSpecification.assignedEmployeeIdEquals(assignedEmployeeId));
        }
        if (taskStatus!=null){
            specification=specification.and(TaskSpecification.taskStatusEquals(taskStatus));
        }
        if (createdAtBefore!=null){
            specification=specification.and(TaskSpecification.createdAtBefore(createdAtBefore));
        }
        if (createdAtAfter!=null){
            specification=specification.and(TaskSpecification.createdAtAfter(createdAtAfter));
        }
        if (dueDateAfter!=null){
            specification=specification.and(TaskSpecification.dueDateAfter(dueDateAfter));
        }
        if (dueDateBefore!=null){
            specification=specification.and(TaskSpecification.dueDateBefore(dueDateBefore));
        }

        return taskRepo.findAll(specification, pageable).map(taskMapper::toDto);

    }


    public TaskResponseDto taskById(Long id) {

        Task task = taskRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task id '" + id + "' not found"));

        return taskMapper.toDto(task);
    }

    public TaskResponseDto updateTask(
            Long id,
            TaskRequestDto dto) {

        Task task = taskRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task id '" + id + "' not found"));

        Project project = projectRepo.findById(dto.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"));

        Employee employee = employeeRepo.findById(
                        dto.getAssignedEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found"));

        if (!project.getTeamMembers().contains(employee)) {
            throw new IllegalStateException(
                    "Employee is not assigned to this project");
        }

        task.setName(dto.getName());
        task.setStatus(dto.getStatus());
        task.setDueDate(dto.getDueDate());
        task.setProject(project);
        task.setAssignedEmployee(employee);

        taskRepo.save(task);

        return taskMapper.toDto(task);
    }

    public void deleteTask(Long id) {

        Task task = taskRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task id '" + id + "' not found"));

        taskRepo.delete(task);
    }

    public TaskResponseDto updateTaskStatus(
            Long taskId,
            TaskStatus status) {

        Task task = taskRepo.findById(taskId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"));

        task.setStatus(status);

        taskRepo.save(task);

        return taskMapper.toDto(task);
    }

    public Page<TaskResponseDto> getMyTasks(Pageable pageable){
        Long employeeId=currentUserService.getCurrentEmpId();
        return taskRepo.findByAssignedEmployee_Id(employeeId,pageable).map(taskMapper::toDto);
    }
}