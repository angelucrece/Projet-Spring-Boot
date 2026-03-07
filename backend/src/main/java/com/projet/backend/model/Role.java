package com.projet.backend.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Cette classe représente l'entité Role dans le modèle de données de l'application.
 * Elle est annotée avec @Entity pour indiquer qu'il s'agit d'une entité JPA et avec @Table pour spécifier le nom de la table correspondante dans la base de données.
 * La classe contient des champs pour l'ID du rôle et son nom, ainsi que les getters et setters correspondants.
 * L'annotation @Id est utilisée pour indiquer que le champ "id" est la clé primaire de l'entité, tandis que l'annotation @GeneratedValue est utilisée pour spécifier que la valeur de ce champ doit être générée automatiquement par la base de données.
 * L'annotation @Column est utilisée pour spécifier le nom de la colonne correspondante dans la table de la base de données, et avec nullable = false pour indiquer que le champ "name" est obligatoire et ne peut pas être nul.
 */
@Entity
@Table(name="role")
@Schema(description = "Représente un rôle dans l'application, avec des informations telles que son nom. Cette classe est utilisée pour gérer les rôles et les permissions des utilisateurs dans l'application.")	
//@Getter
//@Setter
public class Role {
	
	@Schema(description = "L'ID unique du rôle")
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

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	
	@Column(name="name", nullable = false)
	private String name;
}
