package com.ecommerce.AlaeEddine_MsUsers.Service;


import com.ecommerce.AlaeEddine_MsUsers.Model.User;
import com.ecommerce.AlaeEddine_MsUsers.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public User findUserByEmail(String Email)
    {
        User UserByEmail ;
        UserByEmail= userRepository.findByEmail(Email).orElse(null);
        return UserByEmail;
    }

    public User saveUser(User user)
    {
        User userExiste;
        userExiste = userRepository.findByEmail(user.getEmail()).orElse(null);

        if (userExiste != null)
        {
            return null;
        }
        return userRepository.save(user);
    }
}
