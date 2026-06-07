package com.immobilier.controller;

import com.immobilier.entity.Property;
import com.immobilier.entity.User;
import com.immobilier.repository.UserRepository;
import com.immobilier.service.PropertyService;
import com.immobilier.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/properties")
public class PropertyController {
    
    @Autowired
    private PropertyService propertyService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private UserRepository userRepository;
    
    @GetMapping
    public String listProperties(Model model, Authentication authentication) {
        String userRole = authentication.getAuthorities().stream()
                .map(auth -> auth.getAuthority())
                .findFirst()
                .orElse("");
        
        List<Property> properties;
        if (userRole.equals("ROLE_MANAGER")) {
            User manager = userRepository.findByEmail(authentication.getName()).get();
            properties = propertyService.obtenirProprietesByManager(manager.getId());
        } else {
            properties = propertyService.obtenirToutesLesProprietes();
        }
        
        model.addAttribute("properties", properties);
        model.addAttribute("userRole", userRole);
        return "properties/list";
    }
    
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("property", new Property());
        return "properties/form";
    }
    
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @PostMapping("/save")
    public String saveProperty(
            @ModelAttribute Property property,
            Authentication authentication,
            Model model) {
        try {
            if (property.getId() == null) {
                User manager = userRepository.findByEmail(authentication.getName()).get();
                property.setManager(manager);
            }
            propertyService.creerPropriete(property);
            return "redirect:/properties";
        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de la sauvegarde: " + e.getMessage());
            return "properties/form";
        }
    }
    
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Optional<Property> property = propertyService.obtenirProprieteParId(id);
        if (property.isPresent()) {
            model.addAttribute("property", property.get());
            return "properties/form";
        }
        return "redirect:/properties";
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/delete")
    public String deleteProperty(@PathVariable Long id) {
        propertyService.supprimerPropriete(id);
        return "redirect:/properties";
    }
    
    @GetMapping("/{id}")
    public String viewProperty(@PathVariable Long id, Model model) {
        Optional<Property> property = propertyService.obtenirProprieteParId(id);
        if (property.isPresent()) {
            model.addAttribute("property", property.get());
            return "properties/view";
        }
        return "redirect:/properties";
    }
}