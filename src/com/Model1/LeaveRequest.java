package com.Model1;
import java.time.LocalDate;

public class LeaveRequest {
	
	private int id;
	private String reason;
	private LocalDate fromDate;
	private LocalDate toDate;
	private LocalDate appliedOn;
	private String status;
	private long leaveBalance;

	public LeaveRequest(int id, String reason,LocalDate fromDate, LocalDate toDate,LocalDate appliedOn,String status,long leaveBalance) {
		super();
		this.id = id;
		this.reason = reason;
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.status = status;
		this.appliedOn = appliedOn;
		this.leaveBalance=leaveBalance;
	}
	public int getId() {
		return id;
	}
	public void setId() {
		this.id = id;
	}
	public String getReason() {
		return reason;
	}
	public void setReason() {
		this.reason = reason;
	}	public LocalDate getFromDate() {
		return fromDate;
	}
	public void setFromDate() {
		this.fromDate = fromDate;
	}
	public LocalDate getToDate() {
		return toDate;
	}
	public void setToDate() {
		this.toDate = toDate;
	}
	public LocalDate getAppliedOn() {
		return appliedOn;
	}
	public void setApplideOn() {
		this.appliedOn = appliedOn;
	}

	public String getStatus() {
		return status;
	}
	public void setStatus() {
		this.status = status;
	}
	public void setLeaveBalance() {
		this.leaveBalance = leaveBalance;
	}
	public long getLeaveBalance() {
		return leaveBalance;
	}
	
	@Override
	public String toString() {
		return "Id : " + id + "\n"+"Reason : " + reason +"\n"+ "From_Date : " + fromDate +"\n" +"To_Date : " + toDate+"\n"
				+ "Applied_On : " + appliedOn +"\n" +"Status : " + status +"\n"+"Leave_Balance : "+leaveBalance;
	}

}
