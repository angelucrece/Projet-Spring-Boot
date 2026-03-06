package com.projet.backend.controller;

import com.projet.backend.model.Author;
import com.projet.backend.service.AuthorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
/**
 * @author SIMO LUCRECE
 * @version 1.0
 * @since 2024-06-01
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
    @GetMapping
    public List<Author> getAllAuthor() {
        return service.getAllAuthor();
    }

    /**
     * Récupère un auteur par son ID.
     * @GetMapping("/{id}") : Cette annotation indique que la méthode geAuthorId() est mappée à une requête HTTP GET avec un paramètre de chemin {id}.
     * @param id : L'ID de l'auteur à récupérer, qui est extrait de l'URL de la requête.
     * @return : La méthode retourne un Optional contenant l'auteur correspondant à l'ID fourni
     */
    @GetMapping("/{id}")
    public Optional<Author> geAuthorId(@PathVariable Long id) {
        return service.getAuthorId(id);
    }


    /**
     * Crée un nouvel auteur.
     * @param author : L'objet Author à créer, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne l'auteur nouvellement créé après l'avoir enregistré dans la
     */
    @PostMapping
    public Author create(@RequestBody Author author) {
        return service.saveAuthor(author);
    }

    /**
     * Met à jour un auteur existant.
     * @param id
     * @param author
     * @return : La méthode retourne l'auteur mis à jour après l'avoir enregistré dans la base de données.
     */
    @PutMapping("/{id}")
    public Author update(@PathVariable Long id, @RequestBody Author author) {
        author.setId(id);
        return service.saveAuthor(author);
    }

    /**
     * Supprime un auteur par son ID.
     * @param id : L'ID de l'auteur à supprimer, qui est extrait de l'URL de la requête.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteAuthorById(id);
    }
}