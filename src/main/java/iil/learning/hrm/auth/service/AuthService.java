package iil.learning.hrm.auth.service;

import iil.learning.hrm.auth.dto.AuthRequestDto;
import iil.learning.hrm.auth.dto.AuthResponseDto;
import iil.learning.hrm.auth.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    public AuthResponseDto login(AuthRequestDto dto){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.username(),dto.password())
        );
        return new AuthResponseDto(jwtService.generateToken(dto.username()));
    }
}
