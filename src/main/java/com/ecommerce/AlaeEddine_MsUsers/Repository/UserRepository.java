package com.ecommerce.AlaeEddine_MsUsers.Repository;



import com.ecommerce.AlaeEddine_MsUsers.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Rechercher un utilisateur par son email
    Optional<User> findByEmail(String email);

    // Vérifier si un email existe déjà
    boolean existsByEmail(String email);

    // Vérifier si un username existe déjà
    boolean existsByUsername(String username);
}
