package com.DAO1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.Model1.LeaveRequest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ManageLeaveDAO2 {

	String url="jdbc:mysql://localhost:3306/leave_management_system";
	String user="root";
	String password="123@shu-may";
	
	Connection getConnection()throws SQLException {
		
		return DriverManager.getConnection(url,user,password);
	}
	
	public int userValidation(String userName,String password) throws SQLException {
		
		String query="SELECT e_id from batch_14th WHERE User_Name=? AND password=?";
		
		Connection con=getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		
		ps.setString(1,userName);
		ps.setString(2, password);
		
		ResultSet rs=ps.executeQuery();
	
		int id=0;
		while(rs.next()) {

				id=rs.getInt(1);
		}
		return id;
	}


	//INSERT

		public void addLeaveRequest(LeaveRequest e) throws SQLException{
			
			String query="INSERT INTO leave_request(e_id,Reason,From_Date,To_Date,Applied_On,Status,Leave_Balance) VALUES(?,?,?,?,?,?,?)";
			Connection con=getConnection();
			PreparedStatement ps=con.prepareStatement(query);
			
			int id=e.getId();
			String reason=e.getReason();
			LocalDate fromDate=e.getFromDate();
			LocalDate toDate=e.getToDate();
			LocalDate appliedOn=e.getAppliedOn();
			String status=e.getStatus();
			long leaveBalance=e.getLeaveBalance();
			
			ps.setInt(1,id);
			ps.setString(2, reason);
			ps.setDate(3,java.sql.Date.valueOf(fromDate));
			ps.setDate(4,java.sql.Date.valueOf(toDate));
			ps.setDate(5,java.sql.Date.valueOf(appliedOn));
			ps.setString(6,status);
			ps.setLong(7, leaveBalance);
			
			ps.executeUpdate();
	}
		
		public List<LeaveRequest> getHistoryLeaveList(int id)throws SQLException{
			
			List<LeaveRequest>leaveList=new ArrayList<>();
			
			String query="SELECT * FROM leave_request WHERE e_id=?";
			
			Connection con=getConnection();
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setInt(1,id);
			
			ResultSet rs=ps.executeQuery();

			while(rs.next()) {
				
				int eid=rs.getInt(1);
		 		String reason=rs.getString(2);
		        LocalDate fromDate = rs.getDate(3).toLocalDate();
		        LocalDate toDate = rs.getDate(4).toLocalDate();
				LocalDate appliedOn=rs.getDate(5).toLocalDate();
				String status=rs.getString(6);
				int leaveBalance=rs.getInt(7);
				

				
				LeaveRequest lr=new LeaveRequest(eid,reason,fromDate,toDate,appliedOn,status,leaveBalance);
				leaveList.add(lr);
			}
			return leaveList;
			
		}
		
		public int getLeaveDetail(int id,int month,int year)throws SQLException {
			
			String query="SELECT sum(leave_balance) FROM leave_request WHERE e_id=? AND MONTH(From_Date)=? AND YEAR(From_Date)=? AND status='Approved'";
			Connection con=getConnection();
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setInt(1,id);
			ps.setInt(2,month);
			ps.setInt(3, year);
			
			ResultSet rs=ps.executeQuery();
			int leaveBalance=0;
			while(rs.next()) {
				leaveBalance=rs.getInt(1);
			}
			return leaveBalance;
		}
		
		public void createPassword(String password,int id) throws SQLException{
			
			String query="UPDATE batch_14th SET Password=? WHERE e_id=?";
			
			Connection con=getConnection();
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setString(1,password);
			ps.setInt(2, id);
			ps.executeUpdate();
			
		}
}
