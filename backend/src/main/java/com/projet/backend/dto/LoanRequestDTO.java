package com.projet.backend.dto;

import jakarta.validation.constraints.NotNull;
/**
 * @author SIMO LUCRECE
 * @version 1.0
 * Cette classe est un DTO (Data Transfer Object) utilisé pour encapsuler les données nécessaires pour effectuer une demande de prêt de livre.
 * Elle contient des champs pour l'ID de l'utilisateur et l'ID du livre à emprunter, ainsi que les getters et setters correspondants.
 * L'annotation @NotNull est utilisée pour garantir que ces valeurs ne soient pas nulles lors de la validation des données entrantes.
 */
public class LoanRequestDTO {

    /**
     * L'ID de l'utilisateur qui souhaite emprunter un livre. Ce champ est obligatoire et ne peut pas être nul.
     * L'annotation @NotNull est utilisée pour garantir que cette valeur soit fournie lors de la validation des données entrantes.      
     * L'ID de l'utilisateur est essentiel pour identifier qui effectue la demande de prêt et pour associer le prêt à un utilisateur spécifique dans la base de données.
     */
    @NotNull(message = "User ID cannot be null")
    private Long userId;

    /**
     * L'ID du livre que l'utilisateur souhaite emprunter. Ce champ est obligatoire et ne peut pas être nul.
     * L'annotation @NotNull est utilisée pour garantir que cette valeur soit fournie lors de la validation des données entrantes.      
     * L'ID du livre est essentiel pour identifier quel livre l'utilisateur souhaite emprunter et pour vérifier la disponibilité du livre dans la base de données avant de créer un prêt.
     */
    @NotNull(message = "Book ID cannot be null")
    private Long bookId;

    public LoanRequestDTO() {}

    /**
     * Constructeur avec paramètres pour initialiser les champs de la classe.
     * @param userId  : L'ID de l'utilisateur qui souhaite emprunter un livre, qui doit être fourni lors de la validation des données entrantes.
     * @param bookId  : L'ID du livre que l'utilisateur souhaite emprunter, qui doit être fourni lors de la validation des données entrantes.
     */
    public LoanRequestDTO(Long userId, Long bookId) {
        this.userId = userId;
        this.bookId = bookId;
    }

    /**
     * retourne l'ID de l'utilisateur qui souhaite emprunter un livre.
      * @return : La méthode retourne l'ID de l'utilisateur qui souhaite emprunter un livre, ce qui est essentiel pour identifier qui effectue la demande de prêt et pour associer le prêt à un utilisateur spécifique dans la base de données.
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * Définit l'ID de l'utilisateur qui souhaite emprunter un livre.
     * @param userId : L'ID de l'utilisateur à définir, qui doit être fourni lors de la validation des données entrantes.
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * Retourne l'ID du livre que l'utilisateur souhaite emprunter.
     * @return : La méthode retourne l'ID du livre que l'utilisateur souhaite emprunter, ce qui est essentiel pour identifier quel livre l'utilisateur souhaite emprunter et pour vérifier la disponibilité du livre dans la base de données avant de créer un prêt.
     */
    public Long getBookId() {
        return bookId;
    }

    /**
     * Définit l'ID du livre que l'utilisateur souhaite emprunter.
     * @param bookId : L'ID du livre à définir, qui doit être fourni lors de la validation des données entrantes.
     */
    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
}
