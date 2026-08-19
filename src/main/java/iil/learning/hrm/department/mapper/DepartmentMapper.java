package iil.learning.hrm.department.mapper;

import iil.learning.hrm.department.dto.DepartmentRequestDto;
import iil.learning.hrm.department.dto.DepartmentResponseDto;
import iil.learning.hrm.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    @Mapping(target="id",ignore = true)
    Department toEntity(DepartmentRequestDto dto);
    DepartmentResponseDto toDto(Department department);
}
