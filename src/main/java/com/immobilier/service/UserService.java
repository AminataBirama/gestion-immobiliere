package com.immobilier.service;

import com.immobilier.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User creerUtilisateur(User user);
    User mettreAJourUtilisateur(User user);
    void supprimerUtilisateur(Long id);
    Optional<User> obtenirUtilisateurParId(Long id);
    Optional<User> obtenirUtilisateurParEmail(String email);
    List<User> obtenirTousLesUtilisateurs();
    List<User> obtenirUtilisateurParRole(String role);
}