package com.ecommerce.AlaeEddine_MsUsers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class AlaeEddineMsAuthenticationApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlaeEddineMsAuthenticationApplication.class, args);


        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "Test123456";
        String hashedPassword = encoder.encode(password);

        System.out.println(hashedPassword);





        String hash = "$2a$10$tV5e./d9HCg0m48FGtcFROc2LNe8a55yVAQuTkeHfTQ5qo6OIUGLS";

        System.out.println(
                encoder.matches("Test123456", hash)
        );
    }

}
