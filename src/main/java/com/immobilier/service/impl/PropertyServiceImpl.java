package com.immobilier.service.impl;

import com.immobilier.entity.Property;
import com.immobilier.entity.User;
import com.immobilier.repository.PropertyRepository;
import com.immobilier.repository.UserRepository;
import com.immobilier.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyServiceImpl implements PropertyService {
    
    @Autowired
    private PropertyRepository propertyRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    public Property creerPropriete(Property property) {
        property.setDateCreation(LocalDateTime.now());
        return propertyRepository.save(property);
    }
    
    @Override
    public Property mettreAJourPropriete(Property property) {
        property.setDateModification(LocalDateTime.now());
        return propertyRepository.save(property);
    }
    
    @Override
    public void supprimerPropriete(Long id) {
        propertyRepository.deleteById(id);
    }
    
    @Override
    public Optional<Property> obtenirProprieteParId(Long id) {
        return propertyRepository.findById(id);
    }
    
    @Override
    public List<Property> obtenirToutesLesProprietes() {
        return propertyRepository.findAll();
    }
    
    @Override
    public List<Property> obtenirProprietesByManager(Long managerId) {
        Optional<User> manager = userRepository.findById(managerId);
        return manager.map(propertyRepository::findByManager).orElse(List.of());
    }
    
    @Override
    public List<Property> obtenirProprietesByStatut(String statut) {
        return propertyRepository.findByStatut(statut);
    }
}