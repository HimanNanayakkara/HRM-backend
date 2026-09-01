package iil.learning.hrm.auth.controller;

import iil.learning.hrm.auth.dto.AuthRequestDto;
import iil.learning.hrm.auth.dto.AuthResponseDto;
import iil.learning.hrm.auth.dto.MeResponseDto;
import iil.learning.hrm.auth.security.CustomUserDetails;
import iil.learning.hrm.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponseDto login(@Valid @RequestBody AuthRequestDto dto){
        return authService.login(dto);

    }

    @GetMapping("/me")
    public Object me(Authentication authentication){
        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();
        return new MeResponseDto(user.getUsername(),user.getUser().getRole().name());
    }
}

