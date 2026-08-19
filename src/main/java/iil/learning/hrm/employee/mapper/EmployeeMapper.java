package iil.learning.hrm.employee.mapper;

import iil.learning.hrm.employee.dto.EmployeeRequestDto;
import iil.learning.hrm.employee.dto.EmployeeResponseDto;
import iil.learning.hrm.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel ="spring")
public interface EmployeeMapper {
    @Mapping(target = "id", ignore = true)
    Employee toEntity(EmployeeRequestDto dto);

    @Mapping(source = "department.name",target = "departmentName")
    @Mapping(source = "job.title",target = "jobTitle")
    EmployeeResponseDto toDto(Employee employee);



}
