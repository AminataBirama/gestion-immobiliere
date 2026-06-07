package com.immobilier.controller;

import com.immobilier.service.PropertyService;
import com.immobilier.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {
    
    @Autowired
    private PropertyService propertyService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String dashboard(Authentication authentication, Model model) {
        String email = authentication.getName();
        model.addAttribute("email", email);
        model.addAttribute("roles", authentication.getAuthorities());
        model.addAttribute("totalProperties", propertyService.obtenirToutesLesProprietes().size());
        model.addAttribute("totalUsers", userService.obtenirTousLesUtilisateurs().size());
        return "dashboard";
    }
}