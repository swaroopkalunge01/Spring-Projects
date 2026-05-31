package manytomany;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class project 
{
  @Id
	private int pid;
  @Column(name="project_name")
  private String projectname;
  @ManyToMany(mappedBy="projects")
  private List<Emp>emps;
public int getPid() {
	return pid;
}
public void setPid(int pid) {
	this.pid = pid;
}
public String getProjectname() {
	return projectname;
}
public void setProjectname(String projectname) {
	this.projectname = projectname;
}
public List<Emp> getEmps() {
	return emps;
}
public void setEmps(List<Emp> emps) {
	this.emps = emps;
}
public project(int pid, String projectname, List<Emp> emps) {
	super();
	this.pid = pid;
	this.projectname = projectname;
	this.emps = emps;
}
public project() {
	super();
	// TODO Auto-generated constructor stub
}
}