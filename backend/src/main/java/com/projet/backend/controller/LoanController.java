package com.projet.backend.controller;



import com.projet.backend.dto.LoanActionRequest;
import com.projet.backend.dto.LoanRequestDTO;
import com.projet.backend.dto.LoanResponseDTO;
import com.projet.backend.model.Loan;
import com.projet.backend.service.LoanService;
import org.springframework.web.bind.annotation.*;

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
    @PostMapping("/borrow")
    public LoanResponseDTO borrowBook(@RequestBody LoanRequestDTO request) {
        return loanService.borrowBook(request.getUserId(), request.getBookId());
    }

/**
 * Permet à un utilisateur de retourner un livre emprunté.
 * @param request : Un objet LoanActionRequest contenant l'ID du prêt à retourner.
 * @return : Un objet LoanResponseDTO contenant les informations sur le retour effectué.
 */
    @PostMapping("/return")
    public LoanResponseDTO returnBook(@RequestBody LoanActionRequest request) {
        return loanService.returnBook(request.getLoanId());
    }

    /**
     * Permet à un utilisateur d'étendre la durée d'un prêt de livre.
     * @param request : Un objet LoanActionRequest contenant l'ID du prêt à étendre et le nombre de jours supplémentaires souhaités.
     * @return : Un objet LoanResponseDTO contenant les informations sur l'extension du prêt
     */
    @PostMapping("/extend")
    public LoanResponseDTO extendLoan(@RequestBody LoanActionRequest request) {
        return loanService.extendLoan(request.getLoanId(), request.getExtendDays());
    }

    /**
     * Récupère les prêts d'un utilisateur spécifique.
      * @param userId : L'ID de l'utilisateur dont les prêts doivent être récupérés, qui est extrait de l'URL de la requête.
      * @return : Une liste d'objets LoanResponseDTO contenant les informations sur les prêts de l'utilisateur spécifié.
     */
    @GetMapping("/user/{userId}")
    public List<LoanResponseDTO> getUserLoans(@PathVariable Long userId) {
        return loanService.getUserLoans(userId);
    }
}