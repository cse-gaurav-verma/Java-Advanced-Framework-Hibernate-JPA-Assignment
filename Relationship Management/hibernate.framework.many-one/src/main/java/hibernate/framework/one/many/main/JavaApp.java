package hibernate.framework.one.many.main;

import hibernate.framework.one.many.entity.Project;
import hibernate.framework.one.many.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;


public class JavaApp {

    public static void execution() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("Student-Project");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();

        Project project = new Project(101, "Hibernate Project", "ORM");

        Student s1 = new Student();
        s1.setId(1);
        s1.setName("Rahul");
        s1.setMailId("rahul@mail.com");
        s1.setContactNum(9876543210L);
        s1.setProject(project);

        Student s2 = new Student();
        s2.setId(2);
        s2.setName("Amit");
        s2.setMailId("amit@mail.com");
        s2.setContactNum(9876543211L);
        s2.setProject(project);

        em.persist(project);
        em.persist(s1);
        em.persist(s2);

        et.commit();
        em.close();
    }
}