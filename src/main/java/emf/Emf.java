package emf;
import jakarta.persistence.*;
public class Emf {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("bibliotecaPU");
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
}}
