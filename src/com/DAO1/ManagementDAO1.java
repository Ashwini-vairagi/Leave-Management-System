package com.DAO1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import com.Model1.EmployeeModel1;
import com.Model1.LeaveEmployee1;
import com.Model1.LeaveRequest;
import java.util.List;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class ManagementDAO1 {
	

	String url="jdbc:mysql://localhost:3306/leave_management_system";
	String user="root";
	String password="123@shu-may";
	
	Connection getConnection()throws SQLException {
		
		return DriverManager.getConnection(url,user,password);
	}
	
	public boolean isvalidation(String userName,String password) throws SQLException {
		
		boolean flag=false;
		
		String query="SELECT * from batch_14th WHERE User_Name=? AND password=? AND department_name=(SELECT department_name FROM departments WHERE Post='Admin')";
		
		Connection con=getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		
		ps.setString(1,userName);
		ps.setString(2, password);
		
		ResultSet rs=ps.executeQuery();
	
		while(rs.next()) {
				flag= true;
				return flag;
		}
		return flag;
		

	}

	public boolean isIdAvailable(int id) throws SQLException {
		
		boolean flag=false;
		String query="SELECT * from batch_14th WHERE e_id=?";
		
		Connection con=getConnection();
		PreparedStatement ps=con.prepareStatement(query); 
		
		ps.setInt(1,id);
		ResultSet rs=ps.executeQuery();
		
		while(rs.next()) {
			flag=true;
			return flag;
		}
		return flag;
	}
	
	//INSERT

	
	public void addEmployee(EmployeeModel1 e) throws SQLException{
		
		String query="INSERT INTO batch_14th(e_id,First_Name,Last_Name,Department_Name,User_Name,Password) VALUES(?,?,?,?,?,?)";
		Connection con=getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		
		
		int id=e.getId();
		String firstName=e.getFirstName();
		String lastName=e.getLastName();
		String department=e.getDepartment();
		String userName=e.getUserName();
		String password=e.getPassword();
		
		ps.setInt(1,id);
		ps.setString(2, firstName);
		ps.setString(3,lastName);
		ps.setString(4,department);
		ps.setString(5,userName);
		ps.setString(6,password);
		
		ps.executeUpdate();
		
	}
	
	public List<LeaveEmployee1> getPendingLeaveList()throws SQLException{
		
		List<LeaveEmployee1>pendingList=new ArrayList<>();
		
		String query="SELECT b.First_Name,b.Last_Name,b.Department_Name,l.* FROM batch_14th as b INNER JOIN leave_request as l ON b.e_id=l.e_id WHERE Status='Pending'";
		Connection con=getConnection();
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(query);

		while(rs.next()) {
			
			String firstName=rs.getString(1);
			String lastName=rs.getString(2);
			String department=rs.getString(3);
			int id=rs.getInt(4);
	 		String reason=rs.getString(5);
	        LocalDate fromDate = rs.getDate(6).toLocalDate();
	        LocalDate toDate = rs.getDate(7).toLocalDate();
			LocalDate appliedOn=rs.getDate(8).toLocalDate();
			String status=rs.getString(9);

			
			LeaveEmployee1 lr=new LeaveEmployee1(firstName,lastName,department,id,reason,fromDate,toDate,appliedOn,status);
			pendingList.add(lr);
		}
		return pendingList;
		
	}
	
	public int updateStatus(int id,String status,LocalDate appliedOn)throws SQLException {
		
		String query="UPDATE leave_request set Status=? WHERE e_id=? AND Applied_On=?";
		Connection con=getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		
		ps.setString(1,status);
		ps.setInt(2,id);
		ps.setDate(3,java.sql.Date.valueOf(appliedOn));
		int x=ps.executeUpdate();
		
		return x;
	}
	
	public List<LeaveRequest> searchByDate(LocalDate sDate,LocalDate eDate)throws SQLException {
		
		List<LeaveRequest>dateList=new ArrayList<>();
		
		String query="SELECT * FROM leave_request WHERE From_Date BETWEEN ? AND ?";
		Connection con=getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		
		ps.setDate(1, java.sql.Date.valueOf(sDate));
		ps.setDate(2, java.sql.Date.valueOf(eDate));
		
		ResultSet rs=ps.executeQuery();

		while(rs.next()) {
			
			int id=rs.getInt(1);
	 		String reason=rs.getString(2);
	        LocalDate fromDate = rs.getDate(3).toLocalDate();
	        LocalDate toDate = rs.getDate(4).toLocalDate();
			LocalDate appliedOn=rs.getDate(5).toLocalDate();
			String status=rs.getString(6);
			int leaveBalance=rs.getInt(7);

			
			LeaveRequest lr=new LeaveRequest(id,reason,fromDate,toDate,appliedOn,status,leaveBalance);
			dateList.add(lr);
		}
			return dateList;
	}
	public int removeEmployee(int id)throws SQLException {
		
		String query="Delete from batch_14th WHERE e_id=?";
		Connection con=getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		
		ps.setInt(1,id);
		int x=ps.executeUpdate();
		
		return x;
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

}
