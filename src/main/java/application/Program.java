package application;

import domain.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Program {

    public static void main(String[] args) {

        // Inicia o JPA/Hibernate e cria a "fábrica" de conexões de entidades na aplicação
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        // a "emf" (EntityManagerFactory) criou um gerenciador de entidades "em" (EntityManager)
        EntityManager em = emf.createEntityManager();

        Person p = em.find(Person.class,2);

        em.getTransaction().begin();
        em.remove(p);
        em.getTransaction().commit();
        System.out.println("Successfully");
    }
}
