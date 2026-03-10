package hibernate.framework.one.many.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Project {
	@Id
	private int id;
	private String name;
	private String des;
	public Project() {
		super();
	}
	public Project(int id, String name, String des) {
		super();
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
	@Override
	public int hashCode() {
		return Objects.hash(des, id, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Project other = (Project) obj;
		return Objects.equals(des, other.des) && id == other.id && Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "Project [id=" + id + ", name=" + name + ", des=" + des + "]";
	}
	
}

