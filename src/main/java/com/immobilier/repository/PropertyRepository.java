package com.immobilier.repository;

import com.immobilier.entity.Property;
import com.immobilier.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
    List<Property> findByManager(User manager);
    List<Property> findByStatut(String statut);
    List<Property> findByType(String type);
}