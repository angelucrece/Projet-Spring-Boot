package com.projet.backend.controller;


import com.projet.backend.model.Category;
import com.projet.backend.service.CategoryService;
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
    @GetMapping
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
    @PostMapping
    public Category create(@RequestBody Category category) {
        return service.saveCategory(category);
    }

    /**
     * Met à jour une catégorie existante.  
     * @param id : L'ID de la catégorie à mettre à jour, qui est extrait de l'URL de la requête.
     * @param category : L'objet Category contenant les nouvelles données, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne la catégorie mise à jour après l'avoir enregistrée dans la base de données.
     */
    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        return service.saveCategory(category);
    }

    /**
     * Supprime une catégorie par son ID.
     * @param id : L'ID de la catégorie à supprimer, qui est extrait de l'URL de la requête.
     * 
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteCategoryById(id);
    }
}