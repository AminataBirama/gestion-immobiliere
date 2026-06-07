package com.immobilier.controller;

import com.immobilier.entity.Role;
import com.immobilier.entity.User;
import com.immobilier.repository.RoleRepository;
import com.immobilier.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/register")
    public String register(Model model) {
        return "register";
    }
    
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String email,
            @RequestParam String motDePasse,
            @RequestParam String nom,
            @RequestParam String prenom,
            Model model) {
        
        try {
            if (userService.obtenirUtilisateurParEmail(email).isPresent()) {
                model.addAttribute("error", "Cet email est déjà utilisé");
                return "register";
            }
            
            Optional<Role> clientRole = roleRepository.findByNom("CLIENT");
            if (clientRole.isEmpty()) {
                model.addAttribute("error", "Rôle CLIENT non trouvé");
                return "register";
            }
            
            User user = new User();
            user.setEmail(email);
            user.setMotDePasse(motDePasse);
            user.setNom(nom);
            user.setPrenom(prenom);
            user.setRole(clientRole.get());
            user.setActif(true);
            
            userService.creerUtilisateur(user);
            model.addAttribute("success", "Inscription réussie. Vous pouvez maintenant vous connecter.");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de l'inscription: " + e.getMessage());
            return "register";
        }
    }
}