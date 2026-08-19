package iil.learning.hrm.user.mapper;

import iil.learning.hrm.entity.User;
import iil.learning.hrm.user.dto.UserRequestDto;
import iil.learning.hrm.user.dto.UserResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(
            target = "id",
            ignore = true
    )
    User toEntity(UserRequestDto dto);

    @Mapping(
            target="employeeId",
            source="employee.id"
    )
    UserResponseDto toDto(User user);

}
