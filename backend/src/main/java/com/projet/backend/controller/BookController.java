package com.projet.backend.controller;

import com.projet.backend.model.Book;
import com.projet.backend.model.User;
import com.projet.backend.service.BookService;
import com.projet.backend.service.BookServiceImpl;
import com.projet.backend.service.UserService;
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
    @GetMapping
    public List<Book> getAllBook() {
        return service.getAllBook();
    }

    /**
     * Récupère un livre par son ID.
     * @param id : L'ID du livre à récupérer, qui est extrait de l'URL de la requête.
     * @return : La méthode retourne un Optional contenant le livre correspondant à l'ID fourni.
     */
    @GetMapping("/{id}")
    public Optional<Book> getBookById(@PathVariable Long id) {
        return service.getBookById(id);
    }

    /**
     * Crée un nouveau livre.
     * @param book : L'objet Book à créer, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne le livre nouvellement créé après l'avoir enregistré dans la base de données.
     */
    @PostMapping
    public Book create(@RequestBody Book book) {
        return service.saveBook(book);
    }

    /**
     * Met à jour un livre existant.
     * @param id : L'ID du livre à mettre à jour, qui est extrait de l'URL de la requête.
     * @param book : L'objet Book contenant les nouvelles données, qui est extrait du corps de la requête HTTP.
     * @return : La méthode retourne le livre mis à jour après l'avoir enregistré dans la base de données.
     */
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        return service.saveBook(book);
    }

    /**
     * Supprime un livre par son ID.
     * @param id : L'ID du livre à supprimer, qui est extrait de l'URL de la requête.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteBookById(id);
    }
}
