package hibernate.framework.one.many.main;

import hibernate.framework.one.many.entity.Project;
import hibernate.framework.one.many.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class JavaApp {
	public static void execution() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Student-Project");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
		et.begin();

		Student student = new Student();
		student.setId(1);
		student.setName("Rahul");
		student.setMailId("rahul@mail.com");
		student.setContactNum(9876543210L);

		Project p1 = new Project(101, "Hibernate Project", "ORM");
		Project p2 = new Project(102, "Spring Project", "Framework");

		Project[] projects = {p1, p2};

		student.setProjects(projects);

		em.persist(student);

		et.commit();
		em.close();
	}
}
