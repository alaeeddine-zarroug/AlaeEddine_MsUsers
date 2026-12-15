package com.ecommerce.AlaeEddine_MsUsers.DTO;

public  record AuthResponseDTO (
        String accessToken,
        String tokenType,
        long expiresIn
)
{

}

