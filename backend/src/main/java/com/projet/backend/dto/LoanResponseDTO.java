package com.projet.
backend.dto;



import java.time.LocalDate;

import com.projet.backend.model.Loan;
import com.projet.backend.model.LoanStatus;

/**
 * @author SIMO LUCRECE 
 * @version 1.0
 * Cette classe est un DTO (Data Transfer Object) utilisé pour encapsuler les données de réponse liées aux prêts de livres.
 *  Elle contient des champs pour l'ID du prêt, 
 * l'ID et le nom de l'utilisateur, 
 * l'ID et le titre du livre, 
 * les dates de prêt et de retour prévues, 
 * le statut du prêt et les pénalités éventuelles.
 * Le constructeur de cette classe prend un objet Loan en paramètre et initialise les champs du DTO
 * en extrayant les informations pertinentes de l'objet Loan, telles que l'ID du prêt, les détails de l'utilisateur et du livre associés au prêt, les dates de prêt et de retour prévues, le statut du prêt et les pénalités éventuelles.
 * Les getters et setters permettent d'accéder et de modifier les valeurs des champs du DTO.
 */
public class LoanResponseDTO {

    private Long id;
    private Long userId;
    private String userName;
    private Long bookId;
    private String bookTitle;
    private LocalDate loanDate;
    private LocalDate expectedReturnDate;
    private LoanStatus status;
    private Double penalty;

    public LoanResponseDTO() {}

    /**
     * Constructeur qui initialise les champs du DTO en extrayant les informations pertinentes de l'objet Loan fourni en paramètre.
      * @param loan : L'objet Loan à partir duquel les informations sont extraites pour initialiser les champs du DTO, tels que l'ID du prêt, les détails de l'utilisateur et du livre associés au prêt, les dates de prêt et de retour prévues, le statut du prêt et les pénalités éventuelles.
      * Le constructeur utilise les méthodes d'accès de l'objet Loan pour récupérer les informations nécessaires et les assigner aux champs correspondants du DTO, ce qui permet de créer une représentation structurée des données de réponse liées aux prêts de livres.
      * Par exemple, il récupère l'ID du prêt avec loan.getId(), 
      * les détails de l'utilisateur avec loan.getUser().getId() 
      * et loan.getUser().getName(), 
      * les détails du livre avec loan.getBook().getId() et loan.getBook().getTitle(), 
      * les dates de prêt et de retour prévues avec loan.getLoanDate() 
      * et loan.getExpectedReturnDate(), le statut du prêt avec loan.getStatus() 
      * et les pénalités éventuelles avec loan.getPenalty().
     * @param loan
     */
    public LoanResponseDTO(Loan loan) {
        this.id = loan.getId();
        this.userId = loan.getUser().getId();
        this.userName = loan.getUser().getName();
        this.bookId = loan.getBook().getId();
        this.bookTitle = loan.getBook().getTitle();
        this.loanDate = loan.getLoanDate();
        this.expectedReturnDate = loan.getExpectedReturnDate();
        this.status = loan.getStatus();
        this.penalty = loan.getPenalty();
    }

    // Getters et Setters
    /**
     * recupère l'ID du prêt.
      * @return : La méthode retourne l'ID du prêt, ce qui est essentiel pour identifier de manière unique chaque prêt de livre dans la base de données et pour associer les informations de réponse à un prêt spécifique lors de la création d'une réponse à une requête liée aux prêts de livres.
      * Par exemple, lorsque le service de prêt de livre crée un nouveau prêt, il peut utiliser l'ID du prêt pour générer une réponse contenant les détails du prêt, et ce DTO peut être utilisé pour structurer ces informations de manière claire et organisée dans la réponse envoyée au client.
     */
    public Long getId() { return id; }

    /**
     * Définit l'ID du prêt.
     * @param id : L'ID du prêt à définir, qui est essentiel pour identifier de manière unique chaque prêt de livre dans la base de données et pour associer les informations de réponse à un prêt spécifique lors de la création d'une réponse à une requête liée aux prêts de livres.
     * Par exemple, lorsque le service de prêt de livre crée un nouveau prêt, il peut utiliser l'ID du prêt pour générer une réponse contenant les détails du prêt, et ce DTO peut être utilisé pour structurer ces informations de manière claire et organisée dans la réponse envoyée au client.
     */
    public void setId(Long id) { this.id = id; }

    /**
     * recupère l'ID de l'utilisateur qui a effectué le prêt.
      * @return : La méthode retourne l'ID de l'utilisateur qui a effectué le prêt
     */

    public Long getUserId() { return userId; }

    /**
     * Définit l'ID de l'utilisateur qui a effectué le prêt.    
     * @param userId : L'ID de l'utilisateur à définir, qui est essentiel pour identifier de manière unique chaque utilisateur dans la base de données et pour associer les informations de réponse à un utilisateur spécifique lors de la création d'une réponse à une requête liée aux prêts de livres.
     */
    public void setUserId(Long userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public LocalDate getLoanDate() { return loanDate; }
    public void setLoanDate(LocalDate loanDate) { this.loanDate = loanDate; }

    public LocalDate getExpectedReturnDate() { return expectedReturnDate; }
    public void setExpectedReturnDate(LocalDate expectedReturnDate) { this.expectedReturnDate = expectedReturnDate; }

    public LoanStatus getStatus() { return status; }
    public void setStatus(LoanStatus status) { this.status = status; }

    public Double getPenalty() { return penalty; }
    public void setPenalty(Double penalty) { this.penalty = penalty; }
}