package dao;

import entities.Loan;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class LoansDAO {

    private EntityManager em;

    public LoansDAO(EntityManager em) {
        this.em = em;
    }

    public List<Loan> usersLoan(String tessera) {
        return em.createQuery("SELECT p FROM Loan p WHERE p.utente.numeroTessera = :t AND p.dataRestituzioneEffettiva IS NULL", Loan.class).setParameter("t", tessera).getResultList();
    }

    public List<Loan> expiredLoans() {
        return em.createQuery("SELECT p FROM Loan p WHERE p.dataRestituzionePrevista < CURRENT_DATE AND p.dataRestituzioneEffettiva IS NULL", Loan.class).getResultList();
    }
    public List<Loan> getOnGoingLoans(UUID numeroTessera) {
        TypedQuery<Loan> query = em.createQuery(
                "SELECT p FROM Loan p WHERE p.utente.numeroTessera = :tessera " + "AND p.dataRestituzioneEffettiva IS NULL", Loan.class);
        query.setParameter("tessera", numeroTessera);
        return query.getResultList();
    }
    public List<Loan> getPrestitiScaduti() {
        TypedQuery<Loan> query = em.createQuery(
                "SELECT p FROM Loan p WHERE p.dataRestituzioneEffettiva IS NULL " + "AND p.dataRestituzionePrevista < :today", Loan.class);
        query.setParameter("today", LocalDate.now());
        return query.getResultList();
    }

}