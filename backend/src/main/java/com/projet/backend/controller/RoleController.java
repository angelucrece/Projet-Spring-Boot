package com.projet.backend.controller;

import com.projet.backend.model.Author;
import com.projet.backend.model.Role;
import com.projet.backend.service.AuthorService;
import com.projet.backend.service.RoleService;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Operation;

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
@Tag(name = "RoleController" , description = "API pour gérer les rôles")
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
    // Route : GET /api/roles
    @GetMapping
    @Operation(
        summary = "Récupérer tous les rôles",
        description = "Cette méthode permet de récupérer la liste de tous les rôles présents dans la base de données.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200",
                description = "Liste des rôles récupérée avec succès",
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Role.class))
            )
        }
    )
    public List<Role> getAllRoles() {
        return service.getAllRole();
    }

    /**
     * Crée un nouveau rôle.
     * @param role : L'objet Role à créer, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne le rôle nouvellement créé après l'avoir enregistré dans la base de données.  
     */
    // Route : POST /api/roles
    @PostMapping
    @Operation(
        summary = "Créer un nouveau rôle",
        description = "Cette méthode permet de créer un nouveau rôle en fournissant les détails du rôle dans le corps de la requête.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "201",
                description = "Rôle créé avec succès",
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Role.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400",
                description = "Requête invalide, les données du rôle sont incorrectes ou manquantes"
            )
        }
    )
    public Role create(@RequestBody Role role) {
        return service.saveRole(role);
    }

    /**
     * Met à jour un rôle existant.
     * @param id : L'ID du rôle à mettre à jour, qui est extrait de l'URL de la requête.
     * @param role : L'objet Role contenant les nouvelles données du rôle, qui est extrait
     */
    // Route : PUT /api/roles/{id}
    @PutMapping("/{id}")
    @Operation(
        summary = "Mettre à jour un rôle existant",
        description = "Cette méthode permet de mettre à jour les détails d'un rôle existant en fournissant son ID dans l'URL et les nouvelles données dans le corps de la requête.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200",
                description = "Rôle mis à jour avec succès",
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Role.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400",
                description = "Requête invalide, les données du rôle sont incorrectes ou manquantes"
            ),
             @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "404",
                description = "Rôle non trouvé avec l'ID fourni"
            )
        }
    )
    public Role update(@PathVariable Long id, @RequestBody Role role) {
        role.setId(id);
        return service.saveRole(role);
    }

    /**
     * Supprime un rôle par son ID.
     * @param id : L'ID du rôle à supprimer, qui est extrait de l'URL de la requête.
     * @return : La méthode ne retourne rien, elle supprime simplement le rôle correspondant à l'ID fourni de la base de données.  
     */
    // Route : DELETE /api/roles/{id}
    @DeleteMapping("/{id}")
    @Operation(
        summary = "Supprimer un rôle par ID",
        description = "Cette méthode permet de supprimer un rôle existant en fournissant son ID dans l'URL de la requête.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "204",
                description = "Rôle supprimé avec succès"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "404",
                description = "Rôle non trouvé avec l'ID fourni"
            )
        }
    )
    public void delete(@PathVariable Long id) {
        service.deleteRoleById(id);
    }
}