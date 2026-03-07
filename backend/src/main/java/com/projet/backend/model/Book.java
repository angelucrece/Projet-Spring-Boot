package com.projet.backend.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Cette classe représente l'entité Book dans le modèle de données de l'application.
 * Elle est annotée avec @Entity pour indiquer qu'il s'agit d'une entité JPA et avec @Table pour spécifier le nom de la table correspondante dans la base de données.
 * La classe contient des champs pour l'ID du livre, son titre, son ISBN, sa description, la quantité totale et disponible, ainsi que les relations avec les entités Author et Category, et les getters et setters correspondants.
 * L'annotation @ManyToOne est utilisée pour indiquer les relations de type "plusieurs à un" avec les entités Author et Category, tandis que l'annotation @JoinColumn est utilisée pour spécifier les colonnes de jointure correspondantes dans la table de la base de données.
 */
@Entity
@Table(name="book")
@Getter
@Setter
@Schema(description = "Représente un livre dans l'application, avec des informations telles que son titre, son ISBN, sa description, la quantité totale et disponible, ainsi que les relations avec les entités Author et Category. Cette classe est utilisée pour gérer les livres dans l'application.")	
public class Book {
	/**
	 * L'ID du livre, qui est la clé primaire de l'entité. Il est annoté avec @Id pour indiquer qu'il s'agit de la clé primaire et avec @GeneratedValue pour spécifier que sa valeur doit être générée automatiquement par la base de données.
	 * L'annotation @Column est utilisée pour spécifier le nom de la colonne correspondante dans la table de la base de données.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	@Schema(description = "L'ID unique du livre, généré automatiquement par la base de données.", example = "1")
	private Long id;
	
	/**
	 * title : Le titre du livre, qui est un champ de type String. Il est annoté avec @Column pour spécifier le nom de la colonne correspondante dans la table de la base de données, et avec nullable = false pour indiquer que ce champ est obligatoire et ne peut pas être nul.	
	 */
	@Column(nullable = false)
	@Schema(description = "Le titre du livre, utilisé pour identifier le livre dans l'application.", example = "Le Petit Prince")
	private String title;
	
	/**
	 * isbn : L'ISBN du livre, qui est un champ de type String. Il est annoté avec @Column pour spécifier le nom de la colonne correspondante dans la table de la base de données, avec unique = true pour garantir que chaque livre ait un ISBN unique, et avec nullable = false pour indiquer que ce champ est obligatoire et ne peut pas être nul.
	 */
	@Schema(description = "L'ISBN du livre, utilisé pour identifier de manière unique le livre dans l'application.", example = "978-3-16-148410-0")
	@Column(unique = true)
	private String isbn;
	
	/**
	 * description : La description du livre, qui est un champ de type String. Il est annoté avec @Column pour spécifier le nom de la colonne correspondante dans la table de la base de données, et avec columnDefinition = "TEXT" pour indiquer que ce champ doit être stocké en tant que type de données TEXT dans la base de données, ce qui permet de stocker des descriptions plus longues que le type de données String par défaut.
	 */
	@Schema(description = "La description du livre, fournissant des informations supplémentaires sur le livre dans l'application.", example = "Un conte philosophique pour enfants écrit par Antoine de Saint-Exupéry.")
	@Column(columnDefinition = "TEXT")
	private String description;
	
	/**
	 * totalQuantity : La quantité totale de ce livre disponible dans la bibliothèque, qui est un champ de type int. Il est annoté avec @Column pour spécifier le nom de la colonne correspondante dans la table de la base de données, et avec nullable = false pour indiquer que ce champ est obligatoire et ne peut pas être nul.
	 */
	@Schema(description = "La quantité totale de ce livre disponible dans la bibliothèque, utilisée pour gérer les stocks de livres dans l'application.", example = "10")	
	@Column(name="total_quantity", nullable = false)
	private int totalQuantity;
	
	/**
	 * availableQuantity : La quantité disponible de ce livre dans la bibliothèque, qui est un champ de type int. Il est annoté avec @Column pour spécifier le nom de la colonne correspondante dans la table de la base de données, et avec nullable = false pour indiquer que ce champ est obligatoire et ne peut pas être nul.
	 */
	@Schema(description = "La quantité disponible de ce livre dans la bibliothèque, utilisée pour gérer les stocks de livres dans l'application.", example = "7")
	@Column(name="available_quantity", nullable = false)
	private int availableQuantity;
	
	/**
	 * author : L'auteur du livre, qui est une relation de type "plusieurs à un" avec l'entité Author. Il est annoté avec @ManyToOne pour indiquer cette relation et avec @JoinColumn pour spécifier la colonne de jointure correspondante dans la table de la base de données.
	 */
	@Schema(description = "L'auteur du livre, représenté par une relation ManyToOne avec l'entité Author. Cette	 relation permet d'associer chaque livre à un auteur spécifique dans l'application.", example = "1")
	@ManyToOne
	@JoinColumn(name="author_id")
	private Author author;
	
	/**
	 * category : La catégorie du livre, qui est une relation de type "plusieurs à un" avec l'entité Category. Il est annoté avec @ManyToOne pour indiquer cette relation et avec @JoinColumn pour spécifier la colonne de jointure correspondante dans la table de la base de données.
	 */
	@Schema(description = "La catégorie du livre, représentée par une relation ManyToOne avec l'entité Category. Cette relation permet d'organiser les livres en différentes catégories dans l'application.", example = "1")	
	@ManyToOne
	@JoinColumn(name="category_id")
	private Category category;

/**
 * retourne l'ID du livre.
 * @return : La méthode retourne l'ID du livre, ce qui est essentiel pour identifier de manière unique chaque livre dans la base de données et pour associer les informations de réponse à un livre spécifique lors de la création d'une réponse à une requête liée aux livres.
 */
	public Long getId() {
		return id;
	}

	/**
	 * 
	 * @param id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getTotalQuantity() {
		return totalQuantity;
	}

	public void setTotalQuantity(int totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	public int getAvailableQuantity() {
		return availableQuantity;
	}

	public void setAvailableQuantity(int availableQuantity) {
		this.availableQuantity = availableQuantity;
	}

	public Author getAuthor() {
		return author;
	}

	public void setAuthor(Author author) {
		this.author = author;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}
	
	
	
}
