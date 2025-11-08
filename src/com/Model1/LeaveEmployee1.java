package com.Model1;

import java.time.LocalDate;

public class LeaveEmployee1 {
	private String firstName;
	private String lastName;
	private String department;
	private int eid;
	private String reason;
	private LocalDate fromDate;
	private LocalDate toDate;
	private LocalDate appliedOn;
	private String status;
	
	public LeaveEmployee1( String firstName,String lastName,String department,int eid,String reason,LocalDate fromDate,LocalDate toDate,LocalDate appliedOn,String status){
		
		this.firstName=firstName;
		this.lastName=lastName;
		this.department=department;
		this.eid=eid;
		this.reason=reason;
		this.fromDate=fromDate;
		this.toDate=toDate;
		this.appliedOn=appliedOn;
		this.status=status;
		
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public LocalDate getFromDate() {
		return fromDate;
	}

	public void setFromDate(LocalDate fromDate) {
		this.fromDate = fromDate;
	}

	public LocalDate getToDate() {
		return toDate;
	}

	public void setToDate(LocalDate toDate) {
		this.toDate = toDate;
	}

	public LocalDate getAppliedOn() {
		return appliedOn;
	}

	public void setAppliedOn(LocalDate appliedOn) {
		this.appliedOn = appliedOn;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Name : " + firstName + " " + lastName +"\n"+ "Department : " + department+"\n"
				+ "Id : " + eid +"\n"+ "Reason : " + reason + "\n"+"From Date : " + fromDate +"\n"+ "To Date : " + toDate+"\n"
				+ "Applied On : " + appliedOn +"\n"+ "Status : " + status;
	}

}
