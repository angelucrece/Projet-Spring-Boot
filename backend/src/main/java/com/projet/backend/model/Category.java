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
import lombok.Getter;
import lombok.Setter;
/**
 * Cette classe représente l'entité Category dans le modèle de données de l'application.
 * Elle est annotée avec @Entity pour indiquer qu'il s'agit d'une entité JPA et avec @Table pour spécifier le nom de la table correspondante dans la base de données.
 * La classe contient des champs pour l'ID de la catégorie et son nom, ainsi que la relation avec l'entité Book, et les getters et setters correspondants.
 */
@Entity
@Table(name = "category")
@Schema(description = "Représente une catégorie de livres dans l'application, avec des informations telles que son nom. Cette classe est utilisée pour organiser les livres en différentes catégories dans l'application.")	
@Getter
@Setter
public class Category {
	
	@Schema(description = "L'ID unique de la catégorie, généré automatiquement par la base de données.", example = "1")	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	
	@Schema(description = "Le nom de la catégorie, utilisé pour identifier et organiser les livres dans l'application.", example = "Science Fiction")	
	@Column(name="name")
	private String name;
	
	@Schema(description = "Une liste de livres associés à cette catégorie, représentée par une relation OneToMany avec l'entité Book. Cette relation permet d'organiser les livres en différentes catégories dans l'application.", example = "[1, 2, 3]")
	@OneToMany(mappedBy = "category")
	@JsonIgnore
	private List<Book> books;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Book> getBooks() {
		return books;
	}

	public void setBooks(List<Book> books) {
		this.books = books;
	}
	
	
	
}
