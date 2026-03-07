package com.projet.backend.model;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * Cette classe représente l'entité Author dans le modèle de données de l'application.
 * Elle est annotée avec @Entity pour indiquer qu'il s'agit d'une entité JPA et avec @Table pour spécifier le nom de la table correspondante dans la base de données.
 * La classe contient des champs pour l'ID de l'auteur, son nom et une liste de livres associés à cet auteur, ainsi que les getters et setters correspondants.
 */
@Entity
@Table(name="author")
public class Author {
	/**
	 * L'ID de l'auteur, qui est la clé primaire de l'entité. Il est annoté avec @Id pour indiquer qu'il s'agit de la clé primaire et avec @GeneratedValue pour spécifier que sa valeur doit être générée automatiquement par la base de données.
	 * L'annotation @Column est utilisée pour spécifier le nom de la colonne correspondante dans la table de la base de données.
	 */
	@Schema(description = "L'ID unique de l'auteur, généré automatiquement par la base de données.", example = "1")
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	
	/**
	 * name : Le nom de l'auteur, qui est un champ de type String. Il est annoté avec @Column pour spécifier le nom de la colonne correspondante dans la table de la base de données.
	 */
	@Schema(description = "Le nom de l'auteur, utilisé pour identifier et organiser les livres dans l'application.", example = "Antoine de Saint-Exupéry")
	@Column(name="name")
	private String name;
	
	/**
	 * books : Une liste de livres associés à cet auteur. Elle est annotée avec @OneToMany pour indiquer qu'il s'agit d'une relation unidirectionnelle de type "un à plusieurs" avec l'entité Book, et avec @JsonIgnore pour éviter les boucles infinies lors de la sérialisation en JSON.
	 */
	@Schema(description = "Une liste de livres associés à cet auteur, représentée par une relation OneToMany avec l'entité Book. Cette	 relation permet d'associer plusieurs livres à un auteur spécifique dans l'application.", example = "[1, 2, 3]")
	@OneToMany(mappedBy = "author")
	@JsonIgnore
	private List<Book> books;

	/**
	 * 
	 * @return la methode retourne l'ID de l'auteur, ce qui est essentiel pour identifier de manière unique chaque auteur dans la base de données et pour associer les informations de réponse à un auteur spécifique lors de la création d'une réponse à une requête liée aux auteurs.
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Définit l'ID de l'auteur.
	 * @param id : L'ID de l'auteur à définir, qui est la clé primaire de l'entité et doit être généré automatiquement par la base de données.
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Retourne le nom de l'auteur.
	 * @return : La méthode retourne le nom de l'auteur, ce qui est essentiel pour identifier de manière unique chaque auteur dans la base de données et pour associer les informations de réponse à un auteur spécifique lors de la création d'une réponse à une requête liée aux auteurs.
	 */
	public String getName() {
		return name;
	}

	/**
	 * Définit le nom de l'auteur.
	 * @param name : Le nom de l'auteur à définir, qui est un champ de
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Retourne la liste des livres associés à cet auteur.
	 * @return : La méthode retourne une liste de livres associés à cet auteur, ce qui permet d'accéder aux informations sur les livres écrits par cet auteur à partir de l'entité Author.
	 */
	public List<Book> getBooks() {
		return books;
	}

	/**
	 * Définit la liste des livres associés à cet auteur.
	 * @param books : La liste de livres à définir, qui est une relation unidirectionnelle de type "un à plusieurs" avec l'entité Book, ce qui permet d'associer plusieurs livres à un auteur spécifique dans la base de données.
	 */
	public void setBooks(List<Book> books) {
		this.books = books;
	}
	
	
}
