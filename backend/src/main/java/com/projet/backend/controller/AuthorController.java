package com.projet.backend.controller;

import com.projet.backend.model.Author;
import com.projet.backend.service.AuthorService;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;
import java.util.Optional;
/**
 * @author SIMO LUCRECE
 * @version 1.0
 * Cette classe est un contrôleur REST pour gérer les opérations liées aux auteurs. 
 * Elle utilise les annotations Spring pour définir les points de terminaison de l'API et les méthodes HTTP associées.
 * Les méthodes de ce contrôleur permettent de récupérer tous les auteurs, 
 * récupérer un auteur par son ID, 
 * créer un nouvel auteur, 
 * mettre à jour un auteur existant et supprimer un auteur par son ID.
 */
//AuthorController est le controlleur pour les auteurs. Il gère les requêtes HTTP pour les opérations CRUD (Create, Read, Update, Delete) sur les auteurs.
@RestController
@RequestMapping("/api/authors")
@Tag(name = "AuthorController" , description = "API pour gérer les auteurs")
public class AuthorController {
/**Le service AuthorService est injecté dans
 *  le constructeur de AuthorController pour permettre l'accès aux méthodes de service 
 * qui gèrent la logique métier liée aux auteurs.*/
    private final AuthorService service;;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    /**
     * Récupère tous les auteurs.
     * @param : Aucun paramètre n'est nécessaire pour cette méthode.
     * @return : La méthode retourne une liste de tous les auteurs présents dans la base de données.
     */
    // Route : GET /api/authors
    @GetMapping
    @Operation(
        summary = "Récupérer tous les auteurs", 
        description = "Cette méthode permet de récupérer la liste de tous les auteurs présents dans la base de données.",
        responses = {
            @ApiResponse(
                responseCode = "200", 
                description = "Liste des auteurs récupérée avec succès", 
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = Author.class))
            ),
            @ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la récupération des auteurs"
            )
        }
    )
    public List<Author> getAllAuthor() {
        return service.getAllAuthor();
    }

    /**
     * Récupère un auteur par son ID.
     * @GetMapping("/{id}") : Cette annotation indique que la méthode geAuthorId() est mappée à une requête HTTP GET avec un paramètre de chemin {id}.
     * @param id : L'ID de l'auteur à récupérer, qui est extrait de l'URL de la requête.
     * @return : La méthode retourne un Optional contenant l'auteur correspondant à l'ID fourni
     */
    //Route : GET /api/authors/{id}
    @GetMapping("/{id}")
        @Operation(
            summary = "Récupérer un auteur par ID", 
            description = "Cette méthode permet de récupérer un auteur spécifique en fonction de son ID.",
            responses = {
                @ApiResponse(
                    responseCode = "200", 
                    description = "Auteur récupéré avec succès", 
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Author.class))
                ),
                @ApiResponse(
                    responseCode = "404", 
                    description = "Auteur non trouvé pour l'ID fourni"
                ),
                @ApiResponse(
                    responseCode = "500", 
                    description = "Erreur interne du serveur lors de la récupération de l'auteur"
                )
            }
        )
    public Optional<Author> geAuthorId(@PathVariable Long id) {
        return service.getAuthorId(id);
    }


    /**
     * Crée un nouvel auteur.
     * @param author : L'objet Author à créer, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne l'auteur nouvellement créé après l'avoir enregistré dans la
     */
    //Route : POST /api/authors
    @PostMapping
        @Operation(
            summary = "Créer un nouvel auteur", 
            description = "Cette méthode permet de créer un nouvel auteur en fournissant les détails de l'auteur dans le corps de la requête.",
            responses = {
                @ApiResponse(
                    responseCode = "201", 
                    description = "Auteur créé avec succès", 
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Author.class))
                ),
                @ApiResponse(
                    responseCode = "400", 
                    description = "Requête invalide, les données de l'auteur sont incorrectes ou manquantes"
                ),
                @ApiResponse(
                    responseCode = "500", 
                    description = "Erreur interne du serveur lors de la création de l'auteur"
                )
            }
        )
    public Author create(@RequestBody Author author) {
        return service.saveAuthor(author);
    }

    /**
     * Met à jour un auteur existant.
     * @param id
     * @param author
     * @return : La méthode retourne l'auteur mis à jour après l'avoir enregistré dans la base de données.
     */
    //Route : PUT /api/authors/{id}
    @PutMapping("/{id}")
    @Operation(
        summary = "Mettre à jour un auteur existant", 
        description = "Cette méthode permet de mettre à jour les détails d'un auteur existant en fournissant son ID dans l'URL et les nouvelles données dans le corps de la requête.",
        responses = {
            @ApiResponse(
                responseCode = "200", 
                description = "Auteur mis à jour avec succès", 
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = Author.class))
            ),
            @ApiResponse(
                responseCode = "400", 
                description = "Requête invalide, les données de l'auteur sont incorrectes ou manquantes"
            ),
            @ApiResponse(
                responseCode = "404", 
                description = "Auteur non trouvé pour l'ID fourni"
            ),
            @ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la mise à jour de l'auteur"
            )
        }
    )
    public Author update(@PathVariable Long id, @RequestBody Author author) {
        author.setId(id);
        return service.saveAuthor(author);
    }

    /**
     * Supprime un auteur par son ID.
     * @param id : L'ID de l'auteur à supprimer, qui est extrait de l'URL de la requête.
     */
    //Route : DELETE /api/authors/{id}
    @DeleteMapping("/{id}")
    @Operation(
        summary = "Supprimer un auteur par ID", 
        description = "Cette méthode permet de supprimer un auteur spécifique en utilisant son ID.",
        responses = {
            @ApiResponse(
                responseCode = "204", 
                description = "Auteur supprimé avec succès"
            ),
            @ApiResponse(
                responseCode = "404", 
                description = "Auteur non trouvé pour l'ID fourni"
            ),
            @ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la suppression de l'auteur"
            )
        }
    )
    public void delete(@PathVariable Long id) {
        service.deleteAuthorById(id);
    }
}