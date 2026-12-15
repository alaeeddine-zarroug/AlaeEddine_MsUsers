package com.ecommerce.AlaeEddine_MsUsers.Service;




import com.ecommerce.AlaeEddine_MsUsers.DTO.AuthResponseDTO;
import com.ecommerce.AlaeEddine_MsUsers.DTO.AuthRequestDTO;

import com.ecommerce.AlaeEddine_MsUsers.Security.CustomUserDetails;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthResponseDTO login(AuthRequestDTO request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(request.email(), request.password())
                );

        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();

        String token = jwtService.generateToken(user);

        return new AuthResponseDTO(
                token,
                "Bearer",
                jwtService.getExpiration() / 1000
        );
    }
}
