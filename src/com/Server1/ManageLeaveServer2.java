package com.Server1;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;
import com.Model1.LeaveRequest;
import com.DAO1.ManageLeaveDAO2;
import com.DAO1.ManagementDAO1;

import java.util.*;

public class ManageLeaveServer2 {
	Scanner sc=new Scanner(System.in);
	
	ManageLeaveDAO2 mld=new ManageLeaveDAO2();
	ManagementDAO1 dao=new ManagementDAO1();
	

	public int userValidation(String uN1, String userpassword1) throws SQLException {

		int x=mld.userValidation(uN1,userpassword1);
		return x;
	}

	public void addLeaveRequest() throws SQLException{
		
		while(true) {
		
			try {
				System.out.println();
		System.out.println("Enter Employee ID");
		int id=Integer.parseInt(sc.nextLine());
		
		boolean flag=dao.isIdAvailable(id);
		if(flag) { 
		
		System.out.println("Enter Reason");
		String reason=sc.nextLine();
		
		System.out.println("Enter From Date (YYYY-MM-DD)");
		LocalDate fromDate=LocalDate.parse(sc.nextLine());
		System.out.println("Enter To Date (YYYY-MM-DD)");
		LocalDate toDate=LocalDate.parse(sc.nextLine());
	//	System.out.println("Enter Applied On (YYYY-MM-DD)");// i have to improve current date
		LocalDate appliedOn=LocalDate.now();// i improved
		System.out.println();
		
		String status="Pending";
		long days= ChronoUnit.DAYS.between(fromDate, toDate)+1;
		
		LeaveRequest lr=new LeaveRequest(id,reason,fromDate,toDate,appliedOn,status,days); 
		mld.addLeaveRequest(lr);
		System.out.println();
		System.out.println("......Request Added......");
		System.out.println();
		break;
		}
		else {
			System.out.println();
			System.out.println("ID Not Found");
			System.out.println();
		}
			}
			catch(NumberFormatException e) {
				System.out.println();
				System.out.println("Please Enter Valid Input");
				System.out.println();
			}
			catch(DateTimeParseException e2) {
				System.out.println();
				System.out.println("Please Enter Valid Input In [YYYY-MM-DD] Format");
				System.out.println();
			}
		}
}

	public void getHistoryLeaveList(int id)throws SQLException{
		
		
		while(true) {
			try {
		
				System.out.println();
           List<LeaveRequest>leaveList=mld.getHistoryLeaveList(id);
           
           if(leaveList.size()>0) {

				System.out.println();
			System.out.println("......Leave History......");
			System.out.println();

                for(LeaveRequest e:leaveList){
                	System.out.println();
                    System.out.println(e);
					System.out.println();
                }
                break;
           		}
           else {
				System.out.println();
        	   System.out.println("No History");
				System.out.println();
        	   break;
           }
			}
			catch(NumberFormatException e2) {
				System.out.println();
				System.out.println("Please Enter Valid Input");
				System.out.println();
			}
		}
	}
	public void getLeaveDetail(int id2)throws SQLException {
		
		
		int month=0;
			
			try {
				while(true) {
			System.out.println("Enter Month");
			 month=Integer.parseInt(sc.nextLine());
		if(month<=0 || month>12) {
		System.out.println();
		System.out.println("Invalid Month");
		System.out.println();	
		}
		else {
			break;
		}
		}
		System.out.println("Enter Year");
		int year=Integer.parseInt(sc.nextLine());
		int y=dao.getLeaveDetail(id2,month,year);
		
		if(y>0) {
			System.out.println();
		System.out.println("In This Month Your Total Leave= "+y);
		System.out.println();
		}
		else {
			System.out.println();
			System.out.println("Yoy Have Not Taken Any Leave");
			System.out.println();
		}
		
		}
		catch(NumberFormatException e2) {
			System.out.println();
			System.out.println("Please Enter Valid Input");
			System.out.println();
		}

	}
	
	public void createPassword(int id) throws SQLException{
		

		System.out.println("Enter New Password");
		String password=sc.nextLine();
		System.out.println();
		
		mld.createPassword(password,id);
		System.out.println();
		System.out.println("......Password Created......");
		System.out.println();
		}
	
	}
