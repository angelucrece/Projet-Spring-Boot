package com.projet.backend.repository;

import com.projet.backend.model.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * cette classe permet de faire le lien entre l'entité User et la base de données. En étendant JpaRepository, elle hérite de méthodes pour effectuer des opérations CRUD (Create, Read, Update, Delete) sur les objets User dans la base de données. L'annotation @Repository indique que cette interface est un composant de persistance dans le contexte de Spring, ce qui permet à Spring de gérer les exceptions liées à la base de données et d'effectuer d'autres tâches liées à la persistance des données.      
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByName(String name);
}
