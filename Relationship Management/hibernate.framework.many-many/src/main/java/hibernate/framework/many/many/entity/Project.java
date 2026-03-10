package hibernate.framework.many.many.entity;

import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Project {

    @Id
    private int id;
    private String name;
    private String des;

    @ManyToMany(mappedBy = "projects")
    private List<Student> students;

    public Project() {}

    public Project(int id, String name, String des) {
        this.id = id;
        this.name = name;
        this.des = des;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDes() {
		return des;
	}

	public void setDes(String des) {
		this.des = des;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

    // getters and setters
}