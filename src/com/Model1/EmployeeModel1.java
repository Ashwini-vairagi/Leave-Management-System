package com.Model1;

public class EmployeeModel1 {

	private int id;
	private String firstName;
	private String lastName;
	private String department;
	private String userName;
	private String password;
	public EmployeeModel1(int id, String firstName, String lastName, String department, String userName,String password) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.department = department;
		this.userName = userName;
		this.password=password;
	}
	public int getId() {
		return id;
	}
	public void setId() {
		this.id = id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName() {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName() {
		this.lastName = lastName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword() {
		this.password = password;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment() {
		this.department = department;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName() {
		this.userName = userName;
	}
	@Override
	public String toString() {
		return "ID : " + id +"\n"+ "Name : " + firstName +" "+ lastName + "\n"+"Department : "
				+ department+ "\n"+ "User Name : " + userName +"\n"+"Password : "+password;
	}
}
