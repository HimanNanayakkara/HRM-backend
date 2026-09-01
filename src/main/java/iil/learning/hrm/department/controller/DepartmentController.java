package iil.learning.hrm.department.controller;

import iil.learning.hrm.department.dto.DepartmentRequestDto;
import iil.learning.hrm.department.dto.DepartmentResponseDto;
import iil.learning.hrm.department.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService service;


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public DepartmentResponseDto createDept(@RequestBody DepartmentRequestDto dto){
        return service.createDepartment(dto);
    }

    @GetMapping("/{id}")
    public DepartmentResponseDto departmentById(@PathVariable Long id){
        return service.departmentById(id);
    }

    @GetMapping
    public Page<DepartmentResponseDto> getAllDept(@RequestParam(required = false) String name,@PageableDefault(size = 1000) Pageable pageable){
        return service.getAllDepartments(name,pageable);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public DepartmentResponseDto updateDept(@PathVariable Long id, @RequestBody DepartmentRequestDto dto ){
        return service.updateDepartment(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteDept(@PathVariable Long id) {
        service.deleteDepartment(id);
        return "Department successfully deleted";
    }

}
