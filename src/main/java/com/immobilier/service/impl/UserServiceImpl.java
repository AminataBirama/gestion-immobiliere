package com.immobilier.service.impl;

import com.immobilier.entity.User;
import com.immobilier.repository.UserRepository;
import com.immobilier.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public User creerUtilisateur(User user) {
        user.setMotDePasse(passwordEncoder.encode(user.getMotDePasse()));
        return userRepository.save(user);
    }
    
    @Override
    public User mettreAJourUtilisateur(User user) {
        return userRepository.save(user);
    }
    
    @Override
    public void supprimerUtilisateur(Long id) {
        userRepository.deleteById(id);
    }
    
    @Override
    public Optional<User> obtenirUtilisateurParId(Long id) {
        return userRepository.findById(id);
    }
    
    @Override
    public Optional<User> obtenirUtilisateurParEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    @Override
    public List<User> obtenirTousLesUtilisateurs() {
        return userRepository.findAll();
    }
    
    @Override
    public List<User> obtenirUtilisateurParRole(String role) {
        return userRepository.findAll().stream()
                .filter(u -> u.getRole().getNom().equals(role))
                .toList();
    }
}