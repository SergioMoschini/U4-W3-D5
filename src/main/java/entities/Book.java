package entities;

import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "id")
public class Book extends Catalog {

    private String author;
    private String genre;
}