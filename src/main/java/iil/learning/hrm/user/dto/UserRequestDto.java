package iil.learning.hrm.user.dto;

import iil.learning.hrm.enums.Role;

public record UserRequestDto(
        String username,
        String password,
        Role role,
        Long employeeId
) {

}
