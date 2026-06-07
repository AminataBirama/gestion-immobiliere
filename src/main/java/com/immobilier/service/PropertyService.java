package com.immobilier.service;

import com.immobilier.entity.Property;
import java.util.List;
import java.util.Optional;

public interface PropertyService {
    Property creerPropriete(Property property);
    Property mettreAJourPropriete(Property property);
    void supprimerPropriete(Long id);
    Optional<Property> obtenirProprieteParId(Long id);
    List<Property> obtenirToutesLesProprietes();
    List<Property> obtenirProprietesByManager(Long managerId);
    List<Property> obtenirProprietesByStatut(String statut);
}