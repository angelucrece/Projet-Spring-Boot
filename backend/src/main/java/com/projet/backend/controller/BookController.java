package com.projet.backend.controller;

import com.projet.backend.model.Book;
import com.projet.backend.model.User;
import com.projet.backend.service.BookService;
import com.projet.backend.service.BookServiceImpl;
import com.projet.backend.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
/**
 * @author SIMO LUCRECE
 * @version 1.0
 * Cette classe est un contrôleur REST pour gérer les opérations liées aux livres.
 * Elle utilise les annotations Spring pour définir les points de terminaison de l'API et les méthodes HTTP associées.
 * Les méthodes de ce contrôleur permettent de récupérer tous les livres,
 * récupérer un livre par son ID,
 * créer un nouveau livre,
 * mettre à jour un livre existant et supprimer un livre par son ID.
 */

@RestController
@RequestMapping("/api/books")
@Tag(name = "BookController" , description = "API pour gérer les livres")
public class BookController {
/**
 * Le service BookService est injecté dans le constructeur de BookController pour permettre l'accès aux méthodes de service
 * qui gèrent la logique métier liée aux livres.
 */
    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    /**
     * Récupère tous les livres.
     * @return : La méthode retourne une liste de tous les livres présents dans la base de données.
     */
    // Route : GET /api/books
    @GetMapping
    @Operation(
        summary = "Récupérer tous les livres", 
        description = "Cette méthode permet de récupérer la liste de tous les livres présents dans la base de données.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200", 
                description = "Liste des livres récupérée avec succès", 
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Book.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la récupération des livres"
            ) }
        )
    public List<Book> getAllBook() {
        return service.getAllBook();
    }

    /**
     * Récupère un livre par son ID.
     * @param id : L'ID du livre à récupérer, qui est extrait de l'URL de la requête.
     * @return : La méthode retourne un Optional contenant le livre correspondant à l'ID fourni.
     */
    // Route : GET /api/books/{id}
    @GetMapping("/{id}")
    @Operation(
        summary = "Récupérer un livre par son ID", 
        description = "Cette méthode permet de récupérer un livre spécifique en utilisant son ID.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200", 
                description = "Livre récupéré avec succès", 
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Book.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "404", 
                description = "Livre non trouvé avec l'ID fourni"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la récupération du livre"
            )
         }
    )
    public Optional<Book> getBookById(@PathVariable Long id) {
        return service.getBookById(id);
    }

    /**
     * Crée un nouveau livre.
     * @param book : L'objet Book à créer, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne le livre nouvellement créé après l'avoir enregistré dans la base de données.
     */
    // Route : POST /api/books
    @PostMapping
    @Operation(
        summary = "Créer un nouveau livre", 
        description = "Cette méthode permet de créer un nouveau livre enregistré dans la base de données.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "201", 
                description = "Livre créé avec succès", 
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Book.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400", 
                description = "Requête invalide pour la création du livre"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la création du livre"
            )
         }
    )
    public Book create(@RequestBody Book book) {
        return service.saveBook(book);
    }

    /**
     * Met à jour un livre existant.
     * @param id : L'ID du livre à mettre à jour, qui est extrait de l'URL de la requête.
     * @param book : L'objet Book contenant les nouvelles données, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne le livre mis à jour après l'avoir enregistré dans la base de données.
     */
    //Route : PUT /api/books/{id}
    @PutMapping("/{id}")
    @Operation(
        summary = "Mettre à jour un livre", 
        description = "Cette méthode permet de mettre à jour un livre existant enregistré dans la base de données.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200", 
                description = "Livre mis à jour avec succès", 
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = Book.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "404", 
                description = "Livre non trouvé avec l'ID fourni"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la mise à jour du livre"
            )
         }
    )
    public Book update(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        return service.saveBook(book);
    }

    /**
     * Supprime un livre par son ID.
     * @param id : L'ID du livre à supprimer, qui est extrait de l'URL de la requête.
     */
    //Route : DELETE /api/books/{id}
    @DeleteMapping("/{id}")
    @Operation(
        summary = "Supprimer un livre", 
        description = "Cette méthode permet de supprimer un livre existant enregistré dans la base de données.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200", 
                description = "Livre supprimé avec succès"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "404", 
                description = "Livre non trouvé avec l'ID fourni"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500", 
                description = "Erreur interne du serveur lors de la suppression du livre"
            )
         }
    )
    public void delete(@PathVariable Long id) {
        service.deleteBookById(id);
    }
}
