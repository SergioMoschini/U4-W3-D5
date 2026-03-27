package entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;
    private LocalDate dateOfBirth;

    @Column(unique = true)
    private String numeroTessera;

    @OneToMany(mappedBy = "user")
    private List<Loan> loans;
}