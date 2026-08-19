package iil.learning.hrm.user.dto;

import iil.learning.hrm.enums.Role;

public record UserResponseDto(
        Long id,
        String username,
        Role role,
        Long employeeId
) {
}
