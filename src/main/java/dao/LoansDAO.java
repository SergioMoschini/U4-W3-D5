package dao;

import entities.Loan;
import jakarta.persistence.*;
import java.util.List;

public class LoansDAO {

    private EntityManager em;

    public LoansDAO(EntityManager em) {
        this.em = em;
    }

    public List<Loan> usersLoan(String tessera) {
        return em.createQuery("SELECT p FROM Loan p WHERE p.user.numeroTessera = :t AND p.dataRestituzioneEffettiva IS NULL", Loan.class).setParameter("t", tessera).getResultList();
    }

    public List<Loan> prestitiScaduti() {
        return em.createQuery("SELECT p FROM Loan p WHERE p.dataRestituzionePrevista < CURRENT_DATE AND p.dataRestituzioneEffettiva IS NULL", Loan.class).getResultList();
    }
}