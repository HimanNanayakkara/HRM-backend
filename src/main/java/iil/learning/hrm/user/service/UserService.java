package iil.learning.hrm.user.service;

import iil.learning.hrm.employee.repo.EmployeeRepo;
import iil.learning.hrm.entity.Employee;
import iil.learning.hrm.entity.User;
import iil.learning.hrm.user.dto.UserRequestDto;
import iil.learning.hrm.user.dto.UserResponseDto;
import iil.learning.hrm.user.mapper.UserMapper;
import iil.learning.hrm.user.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final EmployeeRepo employeeRepo;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserResponseDto createUser(UserRequestDto request) {

        if (userRepo.existsByUsername(request.username())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepo.existsByEmployeeId(request.employeeId())) {
            throw new RuntimeException("Employee already has a user account");
        }

        Employee employee = employeeRepo.findById(request.employeeId())
                        .orElseThrow(() -> new RuntimeException("Employee not found"));

        User user = User.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .role(request.role())
                .employee(employee)
                .build();

        return userMapper.toDto(
                userRepo.save(user)
        );
    }

    public Page<UserResponseDto> getAllUsers(Pageable pageable) {
        return userRepo.findAll(pageable).map(userMapper::toDto);
    }

    public UserResponseDto updateUser(
            Long id,
            UserRequestDto request
    ) {

        User user = userRepo.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "User not found"
                        )
                );

        User existingUser = userRepo.findByUsername(
                request.username()
        ).orElse(null);

        if (existingUser != null
                && !existingUser.getId().equals(id)) {

            throw new RuntimeException(
                    "Username already exists"
            );
        }

        Employee employee = employeeRepo.findById(
                request.employeeId()
        ).orElseThrow(
                () -> new RuntimeException(
                        "Employee not found"
                )
        );

        user.setUsername(
                request.username()
        );

        user.setRole(
                request.role()
        );

        user.setEmployee(
                employee
        );

        user.setPassword(
                passwordEncoder.encode(
                        request.password()
                )
        );

        User updatedUser = userRepo.save(
                user
        );

        return userMapper.toDto(
                updatedUser
        );
    }

    public void deleteUser(
            Long id
    ) {

        if (!userRepo.existsById(id)) {
            throw new RuntimeException(
                    "User not found"
            );
        }

        userRepo.deleteById(id);
    }

}
