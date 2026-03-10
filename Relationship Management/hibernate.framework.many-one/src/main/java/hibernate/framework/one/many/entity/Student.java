package hibernate.framework.one.many.entity;

import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Student {
	@Id
	private Integer id;
	private String name;
	private String mailId;
	private Long contactNum;
	@ManyToOne
	@JoinColumn(name="project_id")
	private Project project;

	public Student(Integer id, String name, String mailId, Long contactNum, Project project) {
		super();
		this.id = id;
		this.name = name;
		this.mailId = mailId;
		this.contactNum = contactNum;
		this.project = project;
	}

	public Student() {
		super();
	}

	@Override
	public int hashCode() {
		return Objects.hash(contactNum, id, mailId, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(contactNum, other.contactNum) && Objects.equals(id, other.id)
				&& Objects.equals(mailId, other.mailId) && Objects.equals(name, other.name);
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMailId() {
		return mailId;
	}

	public void setMailId(String mailId) {
		this.mailId = mailId;
	}

	public Long getContactNum() {
		return contactNum;
	}

	public void setContactNum(Long contactNum) {
		this.contactNum = contactNum;
	}

	public Project getProjects() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}
}
