package com.projet.backend.model;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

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
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Cette classe représente l'entité User dans le modèle de données de l'application.
 * Elle est annotée avec @Entity pour indiquer qu'il s'agit d'une entité JPA et avec @Table pour spécifier le nom de la table correspondante dans la base de données.
 * La classe contient des champs pour l'ID de l'utilisateur, son nom, son mot de passe, la date de création du compte, la relation avec l'entité Role, ainsi que les getters et setters correspondants.
 * De plus, la classe implémente l'interface UserDetails de Spring Security, ce qui permet d'intégrer la gestion des utilisateurs avec les fonctionnalités de sécurité de Spring Security. Les méthodes de l'interface UserDetails sont implémentées pour fournir les informations nécessaires à l'authentification et à l'autorisation des utilisateurs dans l'application.
 */
@Entity
@Table(name = "users")
@Schema(description = "Représente un utilisateur de l'application, avec des informations telles que son nom, son mot de passe, sa date de création et son rôle. Cette classe implémente l'interface UserDetails de Spring Security pour permettre l'intégration avec les fonctionnalités de sécurité de Spring Security.")
//@Getter
//@Setter
public class User implements UserDetails{

	@Schema(description = "L'identifiant unique de l'utilisateur, généré automatiquement par la base de données.", example = "1")
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	
	@Schema(description = "Le nom de l'utilisateur, utilisé pour l'authentification et l'identification dans l'application.", example = "john")
	@Column(name="name", nullable = false)
	private String name;
	
	@Schema(description = "Le mot de passe de l'utilisateur, utilisé pour l'authentification dans l'application.", example = "password123")
	@Column(nullable = false)
	private String password;
	
	@Schema(description = "La date de création du compte utilisateur, indiquant quand l'utilisateur a été enregistré dans l'application.", example = "2024-01-01")	
	@Column(name="created_at")
	private LocalDate createdAt;
	
	@Schema(description = "Le rôle de l'utilisateur, qui définit les autorisations et les privilèges de l'utilisateur dans l'application. Cette relation est établie avec l'entité Role, permettant de gérer les rôles et les permissions des utilisateurs de manière flexible.")
	@ManyToOne
	@JoinColumn(name="role_id")
	private Role role;

	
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
	    return List.of(new SimpleGrantedAuthority("ROLE_" + role.getName()));
	}

	@Override
	public String getUsername() {
	    return name;
	}

	@Override
	public boolean isAccountNonExpired() {
	    return true;
	}

	@Override
	public boolean isAccountNonLocked() {
	    return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
	    return true;
	}

	@Override
	public boolean isEnabled() {
	    return true;
	}
	
}
