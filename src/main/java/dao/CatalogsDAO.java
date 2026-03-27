package dao;
import entities.*;
import jakarta.persistence.*;
import java.util.List;

public class CatalogsDAO {

    private EntityManager em;

    public CatalogsDAO(EntityManager em) {
        this.em = em;
    }

    public void added(Catalog c) {
        em.getTransaction().begin();
        em.persist(c);
        em.getTransaction().commit();
    }

    public void remove(String isbn) {
        em.getTransaction().begin();
        Catalog c = em.createQuery("SELECT c FROM Catalog c WHERE c.isbn = :isbn", Catalog.class).setParameter("isbn", isbn).getSingleResult();
        em.remove(c);
        em.getTransaction().commit();
    }

    public List<Catalog> searchForTitle(String title) {
        return em.createQuery(
                        "SELECT c FROM Catalog c WHERE LOWER(c.title) LIKE LOWER(:title)", Catalog.class).setParameter("title", "%" + title + "%").getResultList();
    }
}