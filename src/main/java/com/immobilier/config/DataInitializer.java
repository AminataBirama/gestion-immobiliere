package com.immobilier.config;

import com.immobilier.entity.Role;
import com.immobilier.entity.User;
import com.immobilier.repository.RoleRepository;
import com.immobilier.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Initialiser les rôles
        if (roleRepository.count() == 0) {
            Role admin = new Role(null, "ADMIN", "Administrateur avec tous les droits");
            Role manager = new Role(null, "MANAGER", "Manager - Gestion CRUD des propriétés");
            Role client = new Role(null, "CLIENT", "Client - Consultation uniquement");
            
            roleRepository.save(admin);
            roleRepository.save(manager);
            roleRepository.save(client);
            
            // Créer des utilisateurs de test
            Role adminRole = roleRepository.findByNom("ADMIN").get();
            Role managerRole = roleRepository.findByNom("MANAGER").get();
            Role clientRole = roleRepository.findByNom("CLIENT").get();
            
            // Admin
            User adminUser = new User();
            adminUser.setEmail("admin@immobilier.com");
            adminUser.setMotDePasse(passwordEncoder.encode("admin123"));
            adminUser.setNom("Admin");
            adminUser.setPrenom("Système");
            adminUser.setRole(adminRole);
            adminUser.setActif(true);
            adminUser.setDateCreation(LocalDateTime.now());
            userRepository.save(adminUser);
            
            // Manager
            User managerUser = new User();
            managerUser.setEmail("manager@immobilier.com");
            managerUser.setMotDePasse(passwordEncoder.encode("manager123"));
            managerUser.setNom("Manager");
            managerUser.setPrenom("Jean");
            managerUser.setRole(managerRole);
            managerUser.setActif(true);
            managerUser.setDateCreation(LocalDateTime.now());
            userRepository.save(managerUser);
            
            // Client
            User clientUser = new User();
            clientUser.setEmail("client@immobilier.com");
            clientUser.setMotDePasse(passwordEncoder.encode("client123"));
            clientUser.setNom("Client");
            clientUser.setPrenom("Marie");
            clientUser.setRole(clientRole);
            clientUser.setActif(true);
            clientUser.setDateCreation(LocalDateTime.now());
            userRepository.save(clientUser);
        }
    }
}