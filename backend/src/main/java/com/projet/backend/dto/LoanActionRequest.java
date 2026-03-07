package com.projet.backend.dto;

import jakarta.validation.constraints.NotNull;

/**
 * @author SIMO LUCRECE
 * @version 1.0
 * Cette classe est un DTO (Data Transfer Object) utilisé pour encapsuler les données nécessaires pour effectuer des actions sur les prêts de livres, telles que le retour ou la prolongation d'un prêt.
 * Elle contient des champs pour l'ID du prêt et le nombre de jours à ajouter en cas de prolongation, ainsi que les getters et setters correspondants.  
 * L'annotation @NotNull est utilisée pour garantir que l'ID du prêt ne soit pas nul lors de la validation des données entrantes.  
 */
public class LoanActionRequest {

    /**
     * L'ID du prêt sur lequel l'action doit être effectuée (retour ou prolongation). Ce champ est obligatoire et ne peut pas être nul. 
     * L'annotation @NotNull est utilisée pour garantir que cette valeur soit fournie lors de la validation des données entrantes.  
     */
    @NotNull(message = "Loan ID cannot be null")
    private Long loanId;

    /**
     * Le nombre de jours à ajouter en cas de prolongation du prêt. Ce champ est optionnel et peut être nul si l'action est un retour de livre.
     */
    // Pour prolongation, nombre de jours à ajouter
    private Integer extendDays;

    /**
     * Constructeur par défaut.
     */
    public LoanActionRequest() {}

/**
 * Constructeur avec paramètres pour initialiser les champs de la classe.
 * @param loanId : L'ID du prêt sur lequel l'action doit être effectuée.
 * @param extendDays : Le nombre de jours à ajouter en cas de prolongation du prêt.
 */
    public LoanActionRequest(Long loanId, Integer extendDays) {
        this.loanId = loanId;
        this.extendDays = extendDays;
    }

    /**
     * Getters et setters pour les champs de la classe.
     * Ces méthodes permettent d'accéder et de modifier les valeurs des champs loanId et extend
     */

    /**
     * Récupère l'ID du prêt.
     * @return : La méthode retourne l'ID du prêt sur lequel l'action doit être effectuée.
     */
    public Long getLoanId() {
        return loanId;
    }

    /**
     * Définit l'ID du prêt.
     * @param loanId : L'ID du prêt à définir, qui doit être fourni lors de la validation des données entrantes.    
     * L'annotation @NotNull garantit que cette valeur ne peut pas être nulle.  
     */
    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    /** 
     * Récupère le nombre de jours à ajouter en cas de prolongation du prêt.
     * @return : La méthode retourne le nombre de jours à ajouter en cas de prolongation du prêt, ou null si l'action est un retour de livre.
    */
    public Integer getExtendDays() {
        return extendDays;
    }

    /**
     * Définit le nombre de jours à ajouter en cas de prolongation du prêt.
     * @param extendDays : Le nombre de jours à ajouter en cas de prolongation du prêt, qui peut être nul si l'action est un retour de livre.
     */
    public void setExtendDays(Integer extendDays) {
        this.extendDays = extendDays;
    }
}