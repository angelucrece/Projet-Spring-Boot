package com.projet.backend.controller;


import com.projet.backend.model.User;
import com.projet.backend.service.UserService;

import io.swagger.v3.oas.annotations.Operation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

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
@Tag(name = "UserController" , description = "API pour gérer les utilisateurs")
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
    // Route : GET /api/users
    @GetMapping
    @Operation(
        summary = "Récupérer tous les utilisateurs", 
        description = "Cette méthode permet de récupérer la liste de tous les utilisateurs présents dans la base de données.",
        responses = {
            @ApiResponse(
                responseCode = "200", 
                description = "Liste des utilisateurs récupérée avec succès", 
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = User.class))
            ),
            @ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la récupération des utilisateurs"
            )
        }
    )  
    public List<User> getAllBook() {
        return service.getAllUsers();
    }

    /**
     * Récupère un utilisateur par son ID.
     * @param id : L'ID de l'utilisateur à récupérer, qui est extrait de l'URL de la requête.
     * @return : La méthode retourne un Optional contenant l'utilisateur correspondant à l'ID fourni
     */
    //Route : GET /api/users/{id}
    @GetMapping("/{id}")
    @Operation(
        summary = "Récupérer un utilisateur par ID", 
        description = "Cette méthode permet de récupérer les détails d'un utilisateur spécifique en utilisant son ID.",
        responses = {
            @ApiResponse(
                responseCode = "200", 
                description = "Utilisateur récupéré avec succès", 
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = User.class))
            ),
            @ApiResponse(
                responseCode = "404", 
                description = "Utilisateur non trouvé avec l'ID fourni"
            ),
            @ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la récupération de l'utilisateur"
            )
        }
    )   
    public Optional<User> geAuthorId(@PathVariable Long id) {
        return service.getUserById(id);
    }

    /**
     * Crée un nouvel utilisateur.
     * @param user : L'objet User à créer, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne l'utilisateur nouvellement créé après l'avoir enregistré dans la base de données.
     */
    //Route : POST /api/users
    @PostMapping
    @Operation(
        summary = "Créer un nouvel utilisateur", 
        description = "Cette méthode permet de créer un nouvel utilisateur en fournissant les détails de l'utilisateur dans le corps de la requête.",
        responses = {
            @ApiResponse(
                responseCode = "201", 
                description = "Utilisateur créé avec succès", 
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = User.class))
            ),
            @ApiResponse(
                responseCode = "400", 
                description = "Requête invalide, les données de l'utilisateur sont incorrectes ou manquantes"
            ),
            @ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la création de l'utilisateur"
            )
        }
    )
    public User create(@RequestBody User user) {
        return service.saveUser(user);
    }

    /**
     * Met à jour un utilisateur existant.
      * @param id : L'ID de l'utilisateur à mettre à jour, qui est extrait de l'URL de la requête.
      * @param user : L'objet User contenant les nouvelles données de l'utilisateur, qui est extrait du corps de la requête HTTP.
      * @return : La méthode retourne l'utilisateur mis à jour après l'avoir enregistré dans la base de données.
     */
    //Route : PUT /api/users/{id}
    @PutMapping("/{id}")
    @Operation(
        summary = "Mettre à jour un utilisateur existant", 
        description = "Cette méthode permet de mettre à jour les détails d'un utilisateur existant en fournissant son ID dans l'URL et les nouvelles données dans le corps de la requête.",
        responses = {
            @ApiResponse(
                responseCode = "200", 
                description = "Utilisateur mis à jour avec succès", 
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = User.class))
            ),
            @ApiResponse(
                responseCode = "400", 
                description = "Requête invalide, les données de l'utilisateur sont incorrectes ou manquantes"
            ),
            @ApiResponse(
                responseCode = "404", 
                description = "Utilisateur non trouvé avec l'ID fourni"
            ),
            @ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la mise à jour de l'utilisateur"
            )
        }
    )
    public User update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        return service.saveUser(user);
    }


    /**
     * Supprime un utilisateur par son ID.
      * @param id : L'ID de l'utilisateur à supprimer, qui est extrait de l'URL de la requête.
     */
    //Route : DELETE /api/users/{id}
     @Operation(
        summary = "Supprimer un utilisateur par ID", 
        description = "Cette méthode permet de supprimer un utilisateur spécifique en utilisant son ID.",
        responses = {
            @ApiResponse(
                responseCode = "204", 
                description = "Utilisateur supprimé avec succès"
            ),
            @ApiResponse(
                responseCode = "404", 
                description = "Utilisateur non trouvé avec l'ID fourni"
            ),
            @ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la suppression de l'utilisateur"
            )
        }
    )
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteUserById(id);
    }
}
