package entities;



import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User utente;

    @ManyToOne
    private Catalog elemento;

    private LocalDate dataInizioPrestito;
    private LocalDate dataRestituzionePrevista;
    private LocalDate dataRestituzioneEffettiva;

    @PrePersist
    public void calculateDate() {
        this.dataRestituzionePrevista = dataInizioPrestito.plusDays(30);
    }
}