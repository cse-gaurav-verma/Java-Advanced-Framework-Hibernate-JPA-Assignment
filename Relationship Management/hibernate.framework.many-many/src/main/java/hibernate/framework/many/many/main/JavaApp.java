package hibernate.framework.many.many.main;

import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import hibernate.framework.many.many.entity.Project;
import hibernate.framework.many.many.entity.Student;

public class JavaApp {

    public static void execution() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("Student-Project");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();

        Project p1 = new Project(101, "Hibernate Project", "ORM");
        Project p2 = new Project(102, "Spring Project", "Framework");

        Student s1 = new Student();
        s1.setId(1);
        s1.setName("Rahul");
        s1.setMailId("rahul@mail.com");
        s1.setContactNum(9876543210L);

        Student s2 = new Student();
        s2.setId(2);
        s2.setName("Amit");
        s2.setMailId("amit@mail.com");
        s2.setContactNum(9876543211L);

        s1.setProjects(Arrays.asList(p1, p2));
        s2.setProjects(Arrays.asList(p1));

        em.persist(p1);
        em.persist(p2);
        em.persist(s1);
        em.persist(s2);

        et.commit();
        em.close();
    }
}