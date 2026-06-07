package com.immobilier.controller;

import com.immobilier.entity.Role;
import com.immobilier.entity.User;
import com.immobilier.repository.RoleRepository;
import com.immobilier.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @GetMapping("/users")
    public String listUsers(Model model) {
        List<User> users = userService.obtenirTousLesUtilisateurs();
        model.addAttribute("users", users);
        return "admin/users-list";
    }
    
    @GetMapping("/users/create")
    public String createUserForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("roles", roleRepository.findAll());
        return "admin/user-form";
    }
    
    @PostMapping("/users/save")
    public String saveUser(@ModelAttribute User user, Model model) {
        try {
            userService.creerUtilisateur(user);
            return "redirect:/admin/users";
        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de la sauvegarde: " + e.getMessage());
            return "admin/user-form";
        }
    }
    
    @GetMapping("/users/{id}/edit")
    public String editUserForm(@PathVariable Long id, Model model) {
        Optional<User> user = userService.obtenirUtilisateurParId(id);
        if (user.isPresent()) {
            model.addAttribute("user", user.get());
            model.addAttribute("roles", roleRepository.findAll());
            return "admin/user-form";
        }
        return "redirect:/admin/users";
    }
    
    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        userService.supprimerUtilisateur(id);
        return "redirect:/admin/users";
    }
}