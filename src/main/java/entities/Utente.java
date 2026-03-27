package entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
public class Utente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;
    private LocalDate dateOfBirth;

    @Column(unique = true)
    private UUID numeroTessera;

    @OneToMany(mappedBy = "utente")
    private List<Loan> loans;
}