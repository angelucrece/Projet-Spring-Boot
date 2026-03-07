package com.projet.backend.security;

import java.util.Optional;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.projet.backend.model.User;
import com.projet.backend.repository.UserRepository;

/**
 * Cette classe implémente l'interface UserDetailsService de Spring Security, ce qui permet d'intégrer la gestion des utilisateurs avec les fonctionnalités de sécurité de Spring Security. La méthode loadUserByUsername est utilisée pour charger les détails d'un utilisateur à partir de la base de données en fonction de son nom d'utilisateur. Si l'utilisateur n'est pas trouvé, une exception UsernameNotFoundException est levée. Sinon, les détails de l'utilisateur sont retournés pour être utilisés dans le processus d'authentification et d'autorisation.   
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    /**
     * 
     */
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Optional<User> user = userRepository.findByName(username);

        if(user.isEmpty()){
            throw new UsernameNotFoundException("User not found");
        }

        return user.get();
    }
}