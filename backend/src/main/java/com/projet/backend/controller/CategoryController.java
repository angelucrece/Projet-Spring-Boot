package com.projet.backend.controller;


import com.projet.backend.model.Category;
import com.projet.backend.service.CategoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * @author SIMO LUCRECE
 * @version 1.0
 * Cette classe est un contrôleur REST pour gérer les opérations liées aux catégories.
 * Elle utilise les annotations Spring pour définir les points de terminaison de l'API et les méthodes HTTP associées.
 * Les méthodes de ce contrôleur permettent de récupérer toutes les catégories,
 * récupérer une catégorie par son ID,
 * créer une nouvelle catégorie,
 * mettre à jour une catégorie existante et supprimer une catégorie par son ID.
 */
@RestController
@RequestMapping("/api/categories")
@Tag(name = "CategoryController" , description = "API pour gérer les catégories")
public class CategoryController {
/**
 * Le service CategoryService est injecté dans le constructeur de CategoryController pour permettre l'accès aux méthodes de service
 * qui gèrent la logique métier liée aux catégories.
 */
    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

/**
 * Récupère toutes les catégories.
 * @return  : La methode retourne une liste de toutes les categories presentes dans la base de donnees
 */
// Route : GET /api/categories
    @GetMapping
    @io.swagger.v3.oas.annotations.Operation(
        summary = "Récupérer toutes les catégories", 
        description = "Cette méthode permet de récupérer la liste de toutes les catégories présentes dans la base de données.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200", 
                description = "Liste des catégories récupérée avec succès", 
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Category.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la récupération des catégories"
            )
        }
    )
    public List<Category> getAllCategory() {
        return service.getAllCategory();
    }

    /**
     * Récupère une catégorie par son ID.
    * @param id : L'ID de la catégorie à récupérer, qui est extrait de l'URL de la requête.
     * @return : La méthode retourne un Optional contenant la catégorie correspondant à l'ID fourni.
     */
    @GetMapping("/{id}")
    public Optional<Category> geCategoryId(@PathVariable Long id) {
        return service.getCategoryById(id);
    }

    
    /**
     * Crée une nouvelle catégorie.
      * @param category : L'objet Category à créer, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne la catégorie nouvellement créée après l'avoir enregistrée dans
     * @param category
     * @return
     */
    // Route : POST /api/categories
    @PostMapping
    @Operation(
        summary = "Créer une nouvelle catégorie", 
        description = "Cette méthode permet de créer une nouvelle catégorie en fournissant les détails de la catégorie dans le corps de la requête.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "201", 
                description = "Catégorie créée avec succès", 
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Category.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400", 
                description = "Requête invalide, les données de la catégorie sont incorrectes ou manquantes"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la création de la catégorie"
            )
        }
    )
    public Category create(@RequestBody Category category) {
        return service.saveCategory(category);
    }

    /**
     * Met à jour une catégorie existante.  
     * @param id : L'ID de la catégorie à mettre à jour, qui est extrait de l'URL de la requête.
     * @param category : L'objet Category contenant les nouvelles données, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne la catégorie mise à jour après l'avoir enregistrée dans la base de données.
     */
    // Route : PUT /api/categories/{id}
    @PutMapping("/{id}")
    @Operation(
        summary = "Mettre à jour une catégorie existante", 
        description = "Cette méthode permet de mettre à jour les détails d'une catégorie existante en fournissant son ID dans l'URL et les nouvelles données dans le corps de la requête.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200", 
                description = "Catégorie mise à jour avec succès", 
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Category.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400", 
                description = "Requête invalide, les données de la catégorie sont incorrectes ou manquantes"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "404", 
                description = "Catégorie non trouvée avec l'ID fourni"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la mise à jour de la catégorie"
            )
        }
    )
    public Category update(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        return service.saveCategory(category);
    }

    /**
     * Supprime une catégorie par son ID.
     * @param id : L'ID de la catégorie à supprimer, qui est extrait de l'URL de la requête.
     * 
     */
    // Route : DELETE /api/categories/{id}
    @DeleteMapping("/{id}")
    @Operation(
        summary = "Supprimer une catégorie", 
        description = "Cette méthode permet de supprimer une catégorie existante en fournissant son ID dans l'URL.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200", 
                description = "Catégorie supprimée avec succès"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "404", 
                description = "Catégorie non trouvée avec l'ID fourni"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la suppression de la catégorie"
            )
        }
    )
    public void delete(@PathVariable Long id) {
        service.deleteCategoryById(id);
    }
}