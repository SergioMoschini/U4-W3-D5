package entities;

import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "id")
public class Magazine extends Catalog {

    @Enumerated(EnumType.STRING)
    private Periodic periodic;
}