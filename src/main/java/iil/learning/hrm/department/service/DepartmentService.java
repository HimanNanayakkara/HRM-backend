package iil.learning.hrm.department.service;

import iil.learning.hrm.department.dto.DepartmentRequestDto;
import iil.learning.hrm.department.dto.DepartmentResponseDto;
import iil.learning.hrm.department.mapper.DepartmentMapper;
import iil.learning.hrm.department.repo.DepartmentRepo;
import iil.learning.hrm.employee.dto.EmployeeResponseDto;
import iil.learning.hrm.entity.Department;
import iil.learning.hrm.entity.Employee;
import iil.learning.hrm.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepo departmentRepo;
    private final DepartmentMapper departmentMapper;

    public DepartmentResponseDto createDepartment(DepartmentRequestDto requestDto){
        Department department=departmentMapper.toEntity(requestDto);
        departmentRepo.save(department);
        return departmentMapper.toDto(department);
    }

    public Page<DepartmentResponseDto> getAllDepartments(
            String name,
            Pageable pageable
    ){
        Page<Department>deptPage;
        if (name!=null && name.isBlank()){
            deptPage=departmentRepo.findByNameContainingIgnoreCase(name,pageable);
        }else{
        deptPage=departmentRepo.findAll(pageable);}
        return deptPage.map(departmentMapper::toDto);
    }

    public DepartmentResponseDto departmentById(Long id){
        Department department= departmentRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Department id '"+id+"' not found"));
        return departmentMapper.toDto(department);
    }

    public DepartmentResponseDto updateDepartment(Long id, DepartmentRequestDto dto){
        Department department= departmentRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Department id '"+id+"' not found"));
        department.setName(dto.getName());
        departmentRepo.save(department);
        return departmentMapper.toDto(department);

    }

    public void deleteDepartment (Long id){
        Department department= departmentRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Department id '"+id+"' not found"));
        if (!department.getEmployees().isEmpty()) {
            throw new IllegalStateException("Cannot delete department with employees");
        }
        departmentRepo.delete(department);
    }
}
