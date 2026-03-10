package hibernate.framework.one.main;

import hibernate.framework.one.entity.Project;
import hibernate.framework.one.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JavaApp {

	static EntityManagerFactory emf = Persistence.createEntityManagerFactory("Student-Project");

	public static void main(String[] args) {

		createStudent();
		readStudent(1);
		updateStudent(1);
		deleteStudent(1);

		emf.close();
	}

// CREATE
	public static void createStudent() {

		EntityManager em = emf.createEntityManager();

		Project project = new Project(101, "Hibernate Project", "ORM Framework");

		Student student = new Student(1, "Rahul", "rahul@mail.com", 9876543210L, project);

		em.getTransaction().begin();

		em.persist(project);
		em.persist(student);

		em.getTransaction().commit();

		em.close();

		System.out.println("Student inserted successfully");
	}

// READ
	public static void readStudent(int id) {

		EntityManager em = emf.createEntityManager();

		Student student = em.find(Student.class, id);

		if (student != null) {
			System.out.println("Student Details:");
			System.out.println(student);

			System.out.println("Project Details:");
			System.out.println(student.getProject());
		} else {
			System.out.println("Student not found");
		}

		em.close();
	}

// UPDATE
	public static void updateStudent(int id) {

		EntityManager em = emf.createEntityManager();

		em.getTransaction().begin();

		Student student = em.find(Student.class, id);

		if (student != null) {
			student.setName("Updated Name");
			student.setMailId("updated@mail.com");
		}

		em.getTransaction().commit();

		em.close();

		System.out.println("Student updated successfully");
	}

// DELETE
public static void deleteStudent(int id) {

    EntityManager em = emf.createEntityManager();

    em.getTransaction().begin();

    Student student = em.find(Student.class, id);

    if (student != null) {
        em.remove(student);
    }

    em.getTransaction().commit();

    em.close();

    System.out.println("Student deleted successfully");
}

}
