package iil.learning.hrm.user.controller;

import iil.learning.hrm.user.dto.UserRequestDto;
import iil.learning.hrm.user.dto.UserResponseDto;
import iil.learning.hrm.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @PreAuthorize(
            "hasRole('ADMIN') or hasRole('HR')"
    )
    public UserResponseDto createUser(
            @RequestBody UserRequestDto request
    ) {

        return userService.createUser(
                request
        );
    }

    @GetMapping
    @PreAuthorize(
            "hasRole('ADMIN') or hasRole('HR')"
    )
    public Page<UserResponseDto> getAllUsers(
            Pageable pageable
    ) {

        return userService.getAllUsers(
                pageable
        );
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public UserResponseDto updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDto request
    ) {

        return userService.updateUser(
                id,
                request
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public void deleteUser(
            @PathVariable Long id
    ) {

        userService.deleteUser(id);
    }
}