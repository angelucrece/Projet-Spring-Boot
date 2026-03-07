package com.projet.backend.controller;


import com.projet.backend.model.User;
import com.projet.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
/**
 * 
 * @version 1.0
 * Cette classe est un contrôleur REST pour gérer les opérations liées aux utilisateurs.
 * Elle utilise les annotations Spring pour définir les points de terminaison de l'API et les méthodes HTTP associées.
 * Les méthodes de ce contrôleur permettent de récupérer tous les utilisateurs,
 * de créer un nouvel utilisateur, 
 * de mettre à jour un utilisateur existant et de supprimer un utilisateur par son ID.  
 */
@RestController
@RequestMapping("/api/users")
public class UserController {
    /**
     * Le service UserService est injecté dans le constructeur de UserController pour permettre l'accès aux méthodes de service
     * qui gèrent la logique métier liée aux utilisateurs.
     */
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    /**
     * Récupère tous les utilisateurs.
     * @return : La méthode retourne une liste de tous les utilisateurs présents dans la base de données.  
     */
    @GetMapping
    public List<User> getAllBook() {
        return service.getAllUsers();
    }

    /**
     * Récupère un utilisateur par son ID.
     * @param id : L'ID de l'utilisateur à récupérer, qui est extrait de l'URL de la requête.
     * @return : La méthode retourne un Optional contenant l'utilisateur correspondant à l'ID fourni
     */
    @GetMapping("/{id}")
    public Optional<User> geAuthorId(@PathVariable Long id) {
        return service.getUserById(id);
    }

    /**
     * Crée un nouvel utilisateur.
     * @param user : L'objet User à créer, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne l'utilisateur nouvellement créé après l'avoir enregistré dans la base de données.
     */
    @PostMapping
    public User create(@RequestBody User user) {
        return service.saveUser(user);
    }

    /**
     * Met à jour un utilisateur existant.
      * @param id : L'ID de l'utilisateur à mettre à jour, qui est extrait de l'URL de la requête.
      * @param user : L'objet User contenant les nouvelles données de l'utilisateur, qui est extrait du corps de la requête HTTP.
      * @return : La méthode retourne l'utilisateur mis à jour après l'avoir enregistré dans la base de données.
     */
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        return service.saveUser(user);
    }

    /**
     * Supprime un utilisateur par son ID.
      * @param id : L'ID de l'utilisateur à supprimer, qui est extrait de l'URL de la requête.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteUserById(id);
    }
}
