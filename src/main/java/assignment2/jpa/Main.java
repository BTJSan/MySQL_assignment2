package assignment2.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;
import java.util.List;

public class Main {

    static void main() {

        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(Pet.class)
                .managedClass(Owner.class)
                .managedClass(Species.class)
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .property("hibernate.highlight_sql","true")
                .property("jakarta.persistence.jdbc.url", System.getenv("MYSQL_URL"))
                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
             EntityManager em = emf.createEntityManager()) {

            List<Pet> pets = em.createQuery("select p from Pet p", Pet.class).getResultList();

            for (Pet p : pets) {
                IO.println("Id: " + p.getId() + " Name: " + p.getPetName());
            }

        }

    }

}
