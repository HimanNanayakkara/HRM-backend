package iil.learning.hrm.auth.service;

import iil.learning.hrm.auth.dto.AuthRequestDto;
import iil.learning.hrm.auth.dto.AuthResponseDto;
import iil.learning.hrm.auth.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    public AuthResponseDto login(AuthRequestDto dto){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.username(),dto.password())
        );
        UserDetails userDetails = userDetailsService.loadUserByUsername(dto.username());
        return new AuthResponseDto(jwtService.generateToken(userDetails));
    }
}
