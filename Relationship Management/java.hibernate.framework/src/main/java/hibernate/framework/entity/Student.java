package hibernate.framework.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Student implements Serializable {
	@Id
	private Integer id;
	private String name;
	private String mailId;
	public Student() {
		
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
		return Objects.equals(id, other.id) && Objects.equals(mailId, other.mailId) && Objects.equals(name, other.name);
	}
	public Student(Integer id, String name, String mailId) {
		super();
		this.id = id;
		this.name = name;
		this.mailId = mailId;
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
	@Override
	public int hashCode() {
		return Objects.hash(id, mailId, name);
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", mailId=" + mailId + "]";
	}
	
}
