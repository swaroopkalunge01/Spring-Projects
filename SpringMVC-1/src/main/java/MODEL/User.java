package MODEL;
public class User{
private String uname,pass;
public User() {
	super();
}
public User(String uname, String pass) {
	super();
	this.uname = uname;
	this.pass = pass;
}
@Override
public String toString() {
	return "Users [\nuname=" + uname + ", pass=" + pass + "]";
	}
	public String getUname() {
	return uname;
	}
	public void setUname(String uname) {
	this.uname = uname;
	}
	public String getPass() {
	return pass;
	}
	public void setPass(String pass) {
	this.pass = pass;
	} 
}