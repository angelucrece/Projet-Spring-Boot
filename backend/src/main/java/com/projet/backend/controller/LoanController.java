package com.projet.backend.controller;



import com.projet.backend.dto.LoanActionRequest;
import com.projet.backend.dto.LoanRequestDTO;
import com.projet.backend.dto.LoanResponseDTO;
import com.projet.backend.model.Loan;
import com.projet.backend.service.LoanService;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;
import java.util.Optional;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author SIMO LUCRECE
 * @version 1.0
 * Cette classe est un contrôleur REST pour gérer les opérations liées aux prêts de livres.
 * Elle utilise les annotations Spring pour définir les points de terminaison de l'API et les méthodes HTTP associées.
 * Les méthodes de ce contrôleur permettent d'emprunter un livre, 
 * de retourner un livre, d'étendre un prêt et de récupérer les prêts d'un utilisateur.
 */


@RestController
@RequestMapping("/api/loans")
@Tag(name = "LoanController" , description = "API pour gérer les prêts de livres")
public class LoanController {

    /**
     * Le service LoanService est injecté dans le constructeur de LoanController pour permettre l'accès aux méthodes de service
     * qui gèrent la logique métier liée aux prêts de livres.
     */
    @Autowired
    private LoanService loanService;

    /**
     * Permet à un utilisateur d'emprunter un livre.
     * @param request : Un objet LoanRequestDTO contenant les informations nécessaires pour emprunter un livre, telles que l'ID de l'utilisateur et l'ID du livre.
     * @return : Un objet LoanResponseDTO contenant les informations sur le prêt effectué.
     */
    // Route : POST /api/loans/borrow
    @PostMapping("/borrow")
    @Operation(
        summary = "Emprunter un livre",
        description = "Cette méthode permet à un utilisateur d'emprunter un livre en fournissant l'ID de l'utilisateur et l'ID du livre.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200",
                description = "Livre emprunté avec succès",
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = LoanResponseDTO.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400",
                description = "Requête invalide, les données fournies sont incorrectes ou manquantes"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500",
                description = "Erreur interne du serveur lors de l'emprunt du livre"
            )
        }
    )
    public LoanResponseDTO borrowBook(@RequestBody LoanRequestDTO request) {
        return loanService.borrowBook(request.getUserId(), request.getBookId());
    }

/**
 * Permet à un utilisateur de retourner un livre emprunté.
 * @param request : Un objet LoanActionRequest contenant l'ID du prêt à retourner.
 * @return : Un objet LoanResponseDTO contenant les informations sur le retour effectué.
 */
// Route : POST /api/loans/return
    @PostMapping("/return")
    @Operation(
        summary = "Retourner un livre emprunté",
        description = "Cette méthode permet à un utilisateur de retourner un livre emprunté en fournissant l'ID du prêt.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200",
                description = "Livre retourné avec succès",
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = LoanResponseDTO.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400",
                description = "Requête invalide, les données fournies sont incorrectes ou manquantes"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500",
                description = "Erreur interne du serveur lors du retour du livre"
            )
        }
    )
    public LoanResponseDTO returnBook(@RequestBody LoanActionRequest request) {
        return loanService.returnBook(request.getLoanId());
    }

    /**
     * Permet à un utilisateur d'étendre la durée d'un prêt de livre.
     * @param request : Un objet LoanActionRequest contenant l'ID du prêt à étendre et le nombre de jours supplémentaires souhaités.
     * @return : Un objet LoanResponseDTO contenant les informations sur l'extension du prêt
     */
    // Route : POST /api/loans/extend
    @PostMapping("/extend")
    @Operation(
        summary = "Étendre la durée d'un prêt de livre",
        description = "Cette méthode permet à un utilisateur d'étendre la durée d'un prêt de livre en fournissant l'ID du prêt et le nombre de jours supplémentaires souhaités.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200",
                description = "Durée du prêt étendue avec succès",
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = LoanResponseDTO.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400",
                description = "Requête invalide, les données fournies sont incorrectes ou manquantes"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500",
                description = "Erreur interne du serveur lors de l'extension du prêt"
            )
        }
    )
    public LoanResponseDTO extendLoan(@RequestBody LoanActionRequest request) {
        return loanService.extendLoan(request.getLoanId(), request.getExtendDays());
    }

    /**
     * Récupère les prêts d'un utilisateur spécifique.
      * @param userId : L'ID de l'utilisateur dont les prêts doivent être récupérés, qui est extrait de l'URL de la requête.
      * @return : Une liste d'objets LoanResponseDTO contenant les informations sur les prêts de l'utilisateur spécifié.
     */
    // Route : GET /api/loans/user/{userId}
    @GetMapping("/user/{userId}")
    @Operation(
        summary = "Récupérer les prêts d'un utilisateur",
        description = "Cette méthode permet de récupérer la liste des prêts d'un utilisateur spécifique en fournissant l'ID de l'utilisateur.",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200",
                description = "Liste des prêts récupérée avec succès",
                content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = LoanResponseDTO.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "404",
                description = "Utilisateur non trouvé avec l'ID fourni"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "500",
                description = "Erreur interne du serveur lors de la récupération des prêts de l'utilisateur"
            )
        }
    )
    public List<LoanResponseDTO> getUserLoans(@PathVariable Long userId) {
        return loanService.getUserLoans(userId);
    }
}