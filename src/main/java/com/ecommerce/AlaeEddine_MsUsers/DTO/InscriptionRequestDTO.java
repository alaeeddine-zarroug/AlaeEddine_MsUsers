package com.ecommerce.AlaeEddine_MsUsers.DTO;

import com.ecommerce.AlaeEddine_MsUsers.Model.Role;
import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class InscriptionRequestDTO {

    private String username;


    private String email;


    private String password;


    private Role role;

}
