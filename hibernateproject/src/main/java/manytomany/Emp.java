package manytomany;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Emp 
{
	@Id
   private int eid;
   private String name;
   @ManyToMany
   private List<project>projects;
public int getEid() {
	return eid;
}
public void setEid(int eid) {
	this.eid = eid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public List<project> getProjects() {
	return projects;
}
public void setProjects(List<project> projects) {
	this.projects = projects;
}
public Emp(int eid, String name, List<project> projects) {
	super();
	this.eid = eid;
	this.name = name;
	this.projects = projects;
}
public Emp() {
	super();
	// TODO Auto-generated constructor stub
}
}