package org.example;
import entities.*;
import dao.*;
import emf.Emf;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Application {

        private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("bibliotecaPU");
        public static void main(String[] args) {

            EntityManager em = Emf.getEntityManager();

            CatalogsDAO dao = new CatalogsDAO(em);

            Book book = new Book();
            book.setIsbn("372819");
            book.setTitle("LA BBBIBBIA");
            book.setYearPubblicazione(1455);
            book.setNumeroPagine(1282);
            book.setAuthor("CESU'");
            book.setGenre("RELIGGGGIONE");

            dao.add(book);


            System.out.println("Inserito!");
        }
    }


