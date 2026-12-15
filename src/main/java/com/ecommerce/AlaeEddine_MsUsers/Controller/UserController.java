package com.ecommerce.AlaeEddine_MsUsers.Controller;

import com.ecommerce.AlaeEddine_MsUsers.DTO.InscriptionRequestDTO;
import com.ecommerce.AlaeEddine_MsUsers.Model.Role;
import com.ecommerce.AlaeEddine_MsUsers.Model.User;
import com.ecommerce.AlaeEddine_MsUsers.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/User")
@RequiredArgsConstructor
public class UserController
{
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final UserService UserService;

    @PostMapping("/inscription")
    public ResponseEntity<User> Inscription(@RequestBody InscriptionRequestDTO  request)
    {

        String encodedPassword = passwordEncoder.encode(request.getPassword());
     User user = User.builder()
             .email(request.getEmail())
             .password(encodedPassword)
             .role(Role.CLIENT)
             .username(request.getUsername())
             .build();

     User user1=UserService.saveUser(user);

     if(user1==null)
     {
         return  ResponseEntity.badRequest().build();
     }

     return ResponseEntity.ok(user);


    }
}
