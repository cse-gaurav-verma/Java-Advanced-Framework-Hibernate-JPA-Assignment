package hibernate.framework.main;

import hibernate.framework.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class JavaApp {
	public static void execution() {
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Student");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		
		Student s1 = new Student();
		s1.setId(1);
		s1.setName("Raja");
		s1.setMailId("raja@gmail.com");
		
		Student s2 = new Student();
		s2.setId(2);
		s2.setName("Rani");
		s2.setMailId("rani@gmail.com");
		
//		entityManager.persist(s1);
//		entityManager.persist(s2);
		
//		Student student = entityManager.find(Student.class, 1);
//		if(student != null) {
//			System.out.println(student);
//		}else {
//			System.out.println("Student data not found!");
//		}
		Student student = entityManager.find(Student.class, 1);
		if(student != null) {
			student.setMailId("king@gmail.com");
			entityManager.merge(student);
			System.out.println("Updated");
		}else {
			System.out.println("Student data not found");
		}
		
		Student data = entityManager.find(Student.class, 2);
		entityManager.remove(data);
		entityTransaction.commit();
		entityManager.close();
		System.out.println("Hello World!");
	}
}
