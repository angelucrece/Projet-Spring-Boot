package com.projet.backend.model;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
/**
 * Cette classe représente l'entité Loan dans le modèle de données de l'application.
 * Elle est annotée avec @Entity pour indiquer qu'il s'agit d'une entité JPA et avec @Table pour spécifier le nom de la table correspondante dans la base de données.
 */
@Entity
@Table(name="loan")
@Schema(description = "Représente un prêt de livre dans l'application, avec des informations telles que l'utilisateur qui a emprunté le livre, le livre emprunté, la date du prêt, la date de retour prévue, le statut du prêt et les pénalités associées. Cette classe est utilisée pour gérer les prêts de livres dans l'application.")	
public class Loan {
	

	@Schema(description = "L'ID unique du prêt, généré automatiquement par la base de données.", example = "1")
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	
	@Schema(description = "L'utilisateur qui a emprunté le livre, représenté par une relation ManyToOne avec l'entité User.", example = "1")
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

	@Schema(description = "Le livre emprunté, représenté par une relation ManyToOne avec l'entité Book.", example = "1")
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;
	
	@Schema(description = "La date du prêt, indiquant quand le livre a été emprunté.", example = "2024-01-01" )
	@Column(name="loan_date", nullable = false)
	private LocalDate loanDate;
	
	@Schema(description = "La date de retour prévue, indiquant quand le livre doit être retourné.", example = "2026-01-15" )
    @Column(name = "expected_return_date", nullable = false)
    private LocalDate expectedReturnDate;

	@Schema(description = "Le statut du prêt, indiquant si le livre est actuellement emprunté, retourné ou en retard.", example = "EN_COURS" )
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    @Column(name = "penalty", nullable = false)
    private Double penalty = 0.0;
    public Loan(){}
    public Loan( User user, Book book, LocalDate loanDate, LocalDate expectedReturnDate, LoanStatus status, Double penalty){
        this.user = user;
        this.book = book;
        this.loanDate = loanDate;
        this.expectedReturnDate = expectedReturnDate;
        this.status = status;
        this.penalty = penalty;
    }
    
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	public LocalDate getLoanDate() {
		return loanDate;
	}

	public void setLoanDate(LocalDate loanDate) {
		this.loanDate = loanDate;
	}

	public LocalDate getExpectedReturnDate() {
		return expectedReturnDate;
	}

	public void setExpectedReturnDate(LocalDate expectedReturnDate) {
		this.expectedReturnDate = expectedReturnDate;
	}

	public LoanStatus getStatus() {
		return status;
	}

	public void setStatus(LoanStatus status) {
		this.status = status;
	}

	public Double getPenalty() {
		return penalty;
	}

	public void setPenalty(Double penalty) {
		this.penalty = penalty;
	}
}
