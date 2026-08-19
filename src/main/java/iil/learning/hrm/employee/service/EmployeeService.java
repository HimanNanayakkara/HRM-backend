package iil.learning.hrm.employee.service;

import iil.learning.hrm.auth.security.CurrentUserService;
import iil.learning.hrm.department.repo.DepartmentRepo;
import iil.learning.hrm.employee.dto.EmployeeRequestDto;
import iil.learning.hrm.employee.dto.EmployeeResponseDto;
import iil.learning.hrm.employee.mapper.EmployeeMapper;
import iil.learning.hrm.employee.repo.EmployeeRepo;
import iil.learning.hrm.employee.specification.EmployeeSpecification;
import iil.learning.hrm.entity.*;
import iil.learning.hrm.exception.ResourceNotFoundException;
import iil.learning.hrm.job.repo.JobRepo;
import iil.learning.hrm.project.repo.ProjectRepo;
import iil.learning.hrm.task.repo.TaskRepo;
import iil.learning.hrm.user.repo.UserRepo;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final DepartmentRepo departmentRepo;
    private final JobRepo jobRepo;
    private final EmployeeMapper employeeMapper;
    private final CurrentUserService currentUserService;
    private final TaskRepo taskRepo;
    private final UserRepo userRepo;
    private final ProjectRepo projectRepo;


    public EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto){
        Department department = departmentRepo.findById(
                employeeRequestDto.getDepartmentId()).orElseThrow(()-> new ResourceNotFoundException("Department not found")
        );
        Job job = jobRepo.findById(employeeRequestDto.getJobId()).orElseThrow(()-> new ResourceNotFoundException("Job position not found"));
        Employee employee = employeeMapper.toEntity(employeeRequestDto);
        employee.setDepartment(department);
        employee.setJob(job);
        Employee savedEmployee= employeeRepo.save(employee);

        return employeeMapper.toDto(savedEmployee);
    }

    public EmployeeResponseDto getEmployeeId(Long id){
        Employee employee = employeeRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee id "+id+" not found"));
        return employeeMapper.toDto(employee);

    }

    public Page<EmployeeResponseDto> getAllEmployees(
            Pageable pageable
            ){
        Page<Employee>employeePage= employeeRepo.findAll(pageable);
        return employeePage.map(employeeMapper::toDto);
    }

    public Page<EmployeeResponseDto>searchEmployees(
            String firstName,String lastName, String email, Integer minSalary,Integer maxSalary,Long deptId,Long jobId,Pageable pageable){
        Specification<Employee>specification=Specification.where((Specification<Employee>) null);
        if (firstName!=null && !firstName.isBlank()){
            specification=specification.and(EmployeeSpecification.firstNameContains(firstName));
        }
        if (lastName != null && !lastName.isBlank()) {
            specification = specification.and(
                    EmployeeSpecification.lastNameContains(lastName)
            );
        }

        if (email != null && !email.isBlank()) {
            specification = specification.and(
                    EmployeeSpecification.emailContains(email)
            );
        }

        if (minSalary != null) {
            specification = specification.and(
                    EmployeeSpecification.salaryGreaterThan(minSalary)
            );
        }

        if (maxSalary != null) {
            specification = specification.and(
                    EmployeeSpecification.salaryLessThan(maxSalary)
            );
        }

        if (deptId != null) {
            specification = specification.and(
                    EmployeeSpecification.deptIdEquals(deptId)
            );
        }

        if (jobId != null) {
            specification = specification.and(
                    EmployeeSpecification.jobIdEquals(jobId)
            );
        }

        return employeeRepo.findAll(specification, pageable)
                .map(employeeMapper::toDto);

    }


    public EmployeeResponseDto updateEmployee(Long id,EmployeeRequestDto employeeRequestDto){
        Employee employee = employeeRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee id "+id+" not found"));

        Department department= departmentRepo.findById(employeeRequestDto.getDepartmentId())
                .orElseThrow(()-> new ResourceNotFoundException("Department not found"));

        Job job = jobRepo
                .findById(employeeRequestDto.getJobId()).orElseThrow(()-> new ResourceNotFoundException("Job not found"));

        employee.setFirstName(employeeRequestDto.getFirstName());
        employee.setLastName(employeeRequestDto.getLastName());
        employee.setEmail(employeeRequestDto.getEmail());
        employee.setPhone(employeeRequestDto.getPhone());
        employee.setSalary(employeeRequestDto.getSalary());
        employee.setHireDate(employeeRequestDto.getHireDate());
        employee.setDateOfBirth(employeeRequestDto.getDateOfBirth());
        employee.setDepartment(department);
        employee.setJob(job);
        Employee updatedEmp=employeeRepo.save(employee);
        return employeeMapper.toDto(updatedEmp);

    }

    public void deleteEmployee(Long employeeId) {

        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));
        for (Project project:employee.getProjects()){
            project.getTeamMembers().remove(employee);
        }
        employee.getProjects().clear();
        List<Task>tasks= taskRepo.findByAssignedEmployee(employee);
        for (Task task : tasks){
            task.setAssignedEmployee(null);
        }
        taskRepo.saveAll(tasks);
        userRepo.findByEmployee(employee).ifPresent(userRepo::delete);
        List<Project> projects= projectRepo.findByManager(employee);
        projectRepo.saveAll(projects);
        employeeRepo.delete(employee);
        System.out.println("Employee deleted");
    }

    public EmployeeResponseDto getMyProfile(){
        Employee employee =currentUserService.getCurrentEmployee();
        if(employee==null){
            throw new RuntimeException("Current user isn't linked to an employee");
        }
        return employeeMapper.toDto(employee);
    }



}
