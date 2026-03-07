package com.projet.backend.controller;

import com.projet.backend.model.Author;
import com.projet.backend.model.Role;
import com.projet.backend.service.AuthorService;
import com.projet.backend.service.RoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 * @author SIMO LUCRECE
 * @version 1.0
 * Cette classe est un contrôleur REST pour gérer les opérations liées aux rôles.
 * Elle utilise les annotations Spring pour définir les points de terminaison de l'API et les méthodes HTTP associées.
 * Les méthodes de ce contrôleur permettent de récupérer tous les rôles,
 * de créer un nouveau rôle, 
 * de mettre à jour un rôle existant et de supprimer un rôle par son ID.  
 */

@RestController
@RequestMapping("/api/roles")
public class RoleController {
/**
 * Le service RoleService est injecté dans le constructeur de RoleController pour permettre l'accès aux méthodes de service
 * qui gèrent la logique métier liée aux rôles.
 */
    private final RoleService service;

    public RoleController(RoleService service) {
        this.service = service;
    }

    /**
     * Récupère tous les rôles.
     * @return : La méthode retourne une liste de tous les rôles présents dans la base de données.  
     */
    @GetMapping
    public List<Role> getAllRoles() {
        return service.getAllRole();
    }

    /**
     * Crée un nouveau rôle.
     * @param role : L'objet Role à créer, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne le rôle nouvellement créé après l'avoir enregistré dans la base de données.  
     */
    @PostMapping
    public Role create(@RequestBody Role role) {
        return service.saveRole(role);
    }

    /**
     * Met à jour un rôle existant.
     * @param id : L'ID du rôle à mettre à jour, qui est extrait de l'URL de la requête.
     * @param role : L'objet Role contenant les nouvelles données du rôle, qui est extrait
     */
    @PutMapping("/{id}")
    public Role update(@PathVariable Long id, @RequestBody Role role) {
        role.setId(id);
        return service.saveRole(role);
    }

    /**
     * Supprime un rôle par son ID.
     * @param id : L'ID du rôle à supprimer, qui est extrait de l'URL de la requête.
     * @return : La méthode ne retourne rien, elle supprime simplement le rôle correspondant à l'ID fourni de la base de données.  
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteRoleById(id);
    }
}