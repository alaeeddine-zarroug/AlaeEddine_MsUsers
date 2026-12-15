package com.ecommerce.AlaeEddine_MsUsers.Controller;




import com.ecommerce.AlaeEddine_MsUsers.DTO.AuthResponseDTO;
import com.ecommerce.AlaeEddine_MsUsers.DTO.AuthRequestDTO;
import com.ecommerce.AlaeEddine_MsUsers.Service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/User")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody AuthRequestDTO request)
    {

        return ResponseEntity.ok(authService.login(request));
    }
}
