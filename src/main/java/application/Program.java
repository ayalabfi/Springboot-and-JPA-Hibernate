package application;

import domain.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Program {

    public static void main(String[] args) {

        Person p1 = new Person(null, "Carlos da Silva", "carlos@gmail.com");
        Person p2 = new Person(null, "Joaquim Torres", "joaquim@gmail.com");
        Person p3 = new Person(null, "Ana Maria", "ana@gmail.com");

        // Inicia o JPA/Hibernate e cria a "fábrica" de conexões de entidades na aplicação
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        // a "emf" (EntityManagerFactory) criou um gerenciador de entidades "em" (EntityManager)
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(p1);
        em.persist(p2);
        em.persist(p3);
        em.getTransaction().commit();
        System.out.println("Successfully");
    }
}
