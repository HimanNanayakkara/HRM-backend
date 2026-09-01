package iil.learning.hrm.employee.controller;

import iil.learning.hrm.employee.dto.EmployeeRequestDto;
import iil.learning.hrm.employee.dto.EmployeeResponseDto;
import iil.learning.hrm.employee.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
    public EmployeeResponseDto createEmployee (@Valid @RequestBody EmployeeRequestDto dto){
        return employeeService.createEmployee(dto);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
    public EmployeeResponseDto getEmployeeId(@PathVariable Long id){
       return employeeService.getEmployeeId(id);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
    public Page<EmployeeResponseDto> getAllEmployees(@ParameterObject @PageableDefault(size = 1000,sort = "id") Pageable pageable){
        return employeeService.getAllEmployees(pageable);
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
    public ResponseEntity<Page<EmployeeResponseDto>>searchEmployees(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) Integer minSalary,
            @RequestParam(required = false) Integer maxSalary,
            @RequestParam(required = false) Long deptId,
            @RequestParam(required = false) Long jobId,
            @PageableDefault(size = 5,sort = "id") Pageable pageable
    ){
        return ResponseEntity.ok(employeeService.searchEmployees(firstName,lastName,email,minSalary,maxSalary,deptId,jobId,pageable));
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
    public EmployeeResponseDto updateEmployee(@PathVariable Long id, @RequestBody EmployeeRequestDto dto ){
        return employeeService.updateEmployee(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);


    }

    @GetMapping("/me")
    @PreAuthorize("hasAnyRole('EMPLOYEE','HR','MANAGER')")
    public EmployeeResponseDto getMyProfile(){
        return employeeService.getMyProfile();
    }


}
